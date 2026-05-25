package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.usecases.auth.GoogleAuthUseCase
import com.praktika.weatherhealth.domain.usecases.auth.SignInUseCase
import com.praktika.weatherhealth.domain.usecases.auth.SignUpUseCase
import com.praktika.weatherhealth.domain.usecases.user.CreateUserUseCase
import com.praktika.weatherhealth.domain.usecases.user.GetUserIfExistsUseCase
import com.praktika.weatherhealth.domain.usecases.user.RegisterUserDeviceTokenUseCase
import com.praktika.weatherhealth.domain.usecases.user.SendPasswordResetLinkUseCase
import com.praktika.weatherhealth.presentation.events.AuthMainPageEvents
import com.praktika.weatherhealth.presentation.events.SignInPageEvents
import com.praktika.weatherhealth.presentation.events.SignUpPageEvents
import com.praktika.weatherhealth.presentation.model.SignInPageUiModel
import com.praktika.weatherhealth.presentation.model.SignUpPageUiModel
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel(
    private val navigator: Navigator,
    private val registerUserDeviceTokenUseCase: RegisterUserDeviceTokenUseCase,
    private val sendPasswordResetLinkUseCase: SendPasswordResetLinkUseCase,
    private val getUserIfExistsUseCase: GetUserIfExistsUseCase,
    private val createUserUseCase: CreateUserUseCase,
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val googleAuthUseCase: GoogleAuthUseCase,
) : ViewModel() {
    private val _signUpPageUiModel = MutableStateFlow(SignUpPageUiModel())
    val signUpPageUiModel = _signUpPageUiModel.asStateFlow()

    private val _signInPageUiModel = MutableStateFlow(SignInPageUiModel())
    val signInPageUiModel = _signInPageUiModel.asStateFlow()

    fun onAuthMainEvent(event: AuthMainPageEvents) {
        when (event) {
            AuthMainPageEvents.GoogleSignIn -> {
                handleGoogleAuth()
            }

            AuthMainPageEvents.NavigateSignIn -> {
                navigator.navigate(Destination.SignIn.route)
            }

            AuthMainPageEvents.NavigateSignUp -> {
                navigator.navigate(Destination.SignUp.route)
            }
        }
    }

    fun onEventSignUp(event: SignUpPageEvents) {
        when (event) {
            SignUpPageEvents.OnChangeShowPassword -> {
                _signUpPageUiModel.update { uiModel ->
                    uiModel.copy(showPassword = !uiModel.showPassword)
                }
            }

            is SignUpPageEvents.OnEmailChange -> {
                _signUpPageUiModel.update { uiModel ->
                    uiModel.copy(
                        email = event.email.filterEmptyChars(),
                        isEmailError = !event.email.validateEmail(),
                        isEmailCollision = false
                    )
                }
            }

            SignUpPageEvents.OnGoBack -> {
                navigator.back()
            }

            SignUpPageEvents.OnGoogleSignIn -> {
                handleGoogleAuth()
            }

            SignUpPageEvents.OnNavigateSignIn -> {
                navigator.navigate(Destination.SignIn.route)
            }

            is SignUpPageEvents.OnPasswordChange -> {
                _signUpPageUiModel.update { uiModel ->
                    uiModel.copy(
                        password = event.password.filterPasswordChars(),
                        isPasswordLengthError = !event.password.validatePasswordLength(),
                        isRepeatPasswordError = event.password != uiModel.repeatPassword
                    )
                }
            }

            is SignUpPageEvents.OnRepeatPasswordChange -> {
                _signUpPageUiModel.update { uiModel ->
                    uiModel.copy(
                        repeatPassword = event.repeatPassword.filterPasswordChars(),
                        isRepeatPasswordError = event.repeatPassword != uiModel.password
                    )
                }
            }

            SignUpPageEvents.OnSignUp -> {
                viewModelScope.launch {
                    if (_signUpPageUiModel.value.password == _signUpPageUiModel.value.repeatPassword) {
                        _signUpPageUiModel.update { uiModel ->
                            uiModel.copy(showLoading = true)
                        }
                        val result =
                            signUpUseCase(
                                _signUpPageUiModel.value.email,
                                _signUpPageUiModel.value.password
                            )
                        result.fold(
                            onSuccess = { auth ->
                                createUserUseCase(
                                    User(id = auth.user!!.uid, email = auth.user!!.email.toString())
                                ).onSuccess {
                                    navigator.navigate(Destination.ForecastGraph.route)
                                }.onFailure {
                                    _signUpPageUiModel.update { uiModel ->
                                        uiModel.copy(showLoading = false)
                                    }
                                }
                            },
                            onFailure = { e ->
                                _signUpPageUiModel.update { uiModel ->
                                    uiModel.copy(
                                        isEmailCollision = e is FirebaseAuthUserCollisionException || e is FirebaseAuthInvalidCredentialsException
                                    )
                                }
                                Log.d("SignUp error", e.toString())
                            }
                        )
                    } else {
                        _signUpPageUiModel.update { uiModel ->
                            uiModel.copy(showLoading = false)
                        }
                    }
                }
            }
        }
    }

    fun onEventSignIn(event: SignInPageEvents) {
        when (event) {
            SignInPageEvents.OnChangeForgotPassword -> {
                _signInPageUiModel.update { uiModel ->
                    uiModel.copy(showForgotPasswordDialog = !uiModel.showForgotPasswordDialog)
                }
            }

            SignInPageEvents.OnChangeShowPassword -> {
                _signInPageUiModel.update { uiModel ->
                    uiModel.copy(showPassword = !uiModel.showPassword)
                }
            }

            is SignInPageEvents.OnEmailChange -> {
                _signInPageUiModel.update { uiModel ->
                    uiModel.copy(
                        email = event.email.filterEmptyChars(),
                        isEmailError = !event.email.validateEmail(),
                    )
                }
            }

            SignInPageEvents.OnGoBack -> {
                navigator.back()
            }

            SignInPageEvents.OnGoogleSignIn -> {
                handleGoogleAuth()
            }

            SignInPageEvents.OnNavigateSignUp -> {
                navigator.navigate(Destination.SignUp.route)
            }

            is SignInPageEvents.OnPasswordChange -> {
                _signInPageUiModel.update { uiModel ->
                    uiModel.copy(password = event.password.filterPasswordChars())
                }
            }

            SignInPageEvents.OnSendPasswordResetLink -> {
                viewModelScope.launch {
                    sendPasswordResetLinkUseCase(_signInPageUiModel.value.email).onFailure { error ->
                        Log.d("Reset password", error.toString())
                    }
                }
            }

            SignInPageEvents.OnSignIn -> {
                viewModelScope.launch {
                    _signInPageUiModel.update { uiModel ->
                        uiModel.copy(showLoading = true)
                    }
                    val result = signInUseCase(
                        _signInPageUiModel.value.email,
                        _signInPageUiModel.value.password
                    )
                    result.fold(
                        onSuccess = { auth ->
                            auth.user?.uid?.let {
                                registerUserDeviceTokenUseCase(it).onSuccess {
                                    _signInPageUiModel.update { uiModel ->
                                        uiModel.copy(showLoading = false)
                                    }
                                    navigator.navigate(Destination.ForecastGraph.route)
                                }.onFailure { Log.d("token", it.toString()) }
                            }
                        },
                        onFailure = { e ->
                            Log.d("SignIn error", e.message.toString())
                            _signInPageUiModel.update { uiModel ->
                                uiModel.copy(
                                    showLoading = false,
                                    isPasswordError = e is FirebaseAuthInvalidCredentialsException
                                )
                            }
                        }
                    )
                }
            }
        }
    }

    fun String.validatePasswordLength(): Boolean {
        return this.length >= 5 && this.length <= 20
    }

    fun String.validateEmail(): Boolean {
        val emailRegex = """^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$""".toRegex()
        return matches(emailRegex)
    }

    fun String.filterEmptyChars(): String {
        return this.filterNot { char ->
            val emptyChars = setOf(
                '\u2800',
                '\u200B',
                '\u2060',
                '\uFEFF'
            )
            char in emptyChars
        }
    }

    fun String.filterPasswordChars(): String {
        return this.filter { char ->
            char in 'a'..'z' || char in 'A'..'Z' ||
                    char in '0'..'9' ||
                    char in "!@#$%^&*()_+-=[]{}|;:,.<>?~"
        }
    }

    private fun handleGoogleAuth() {
        viewModelScope.launch {
            _signInPageUiModel.update { uiModel -> uiModel.copy(showLoading = true) }
            _signUpPageUiModel.update { uiModel -> uiModel.copy(showLoading = true) }

            val result = googleAuthUseCase()
            result.fold(
                onSuccess = { auth ->
                    val firebaseUser = auth.user ?: return@launch

                    val userResult = getUserIfExistsUseCase(firebaseUser.uid)

                    userResult
                        .onSuccess { user ->
                            Log.d("UserExists", user.toString())

                            if (user != null) {
                                registerUserDeviceTokenUseCase(user.id).onSuccess {
                                    navigator.navigate(Destination.ForecastGraph.route)
                                }.onFailure { Log.d("token", it.toString()) }
                            } else {
                                createUserUseCase(
                                    User(
                                        id = firebaseUser.uid,
                                        email = firebaseUser.email.orEmpty()
                                    )
                                ).onSuccess {
                                    registerUserDeviceTokenUseCase(firebaseUser.uid).onSuccess {
                                        navigator.navigate(Destination.ForecastGraph.route)
                                    }
                                }.onFailure {
                                    _signInPageUiModel.update { uiModel -> uiModel.copy(showLoading = false) }
                                    _signUpPageUiModel.update { uiModel -> uiModel.copy(showLoading = false) }
                                    Log.d("CreateUser", it.stackTraceToString())
                                }
                            }
                        }
                        .onFailure {
                            _signInPageUiModel.update { uiModel -> uiModel.copy(showLoading = false) }
                            _signUpPageUiModel.update { uiModel -> uiModel.copy(showLoading = false) }
                            Log.d("GetUser", it.stackTraceToString())
                        }
                },
                onFailure = { e ->
                    Log.d("GoogleAuth", e.stackTraceToString())
                }
            )
        }
    }
}