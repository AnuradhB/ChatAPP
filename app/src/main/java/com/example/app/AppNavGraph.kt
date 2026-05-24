package com.sayhio.app

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app.commonMethods.AuthViewModel
import com.example.app.commonMethods.UserPreferences
import com.example.app.presentation.auth.RegisterScreen
import com.example.app.presentation.setting.ProfileScreen
import com.example.app.presentation.users.SearchUser
import com.sayhio.app.presentation.ChatListScreen
import com.sayhio.app.presentation.ChatScreen
import com.sayhio.app.presentation.EditProfileScreen
import com.sayhio.app.presentation.LoginScreen
import com.sayhio.app.presentation.OtpScreen
import com.sayhio.app.presentation.setting.SettingScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// ✅ Routes (best practice)
object Routes {
    const val LOGIN = "login"
    const val OTP = "otp"
    const val CHAT_LIST = "chatList"
    const val CHAT_DETAIL = "chat_detail"
    const val SEARCH_USER = "search_user"
    const val SETTING = "setting"
    const val PROFILE = "profile"
    const val EDIT_PROFILE = "edit_profile"
    const val REGISTER = "register"
    const val SPLASH = "splash"
}

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val authViewModel: AuthViewModel = viewModel()


    val context = LocalContext.current

    val isLogin =
        UserPreferences(context)
            .isLogin
            .collectAsState(initial = null)



    NavHost(
        navController = navController,
        startDestination =

            Routes.SPLASH

    ) {

        composable(Routes.SPLASH) {

//            val isLogin =
//                UserPreferences(context)
//                    .isLogin
//                    .collectAsState(initial = false )


            LaunchedEffect(isLogin.value) {

                // Wait until datastore loads
                if (isLogin.value == null) {
                    return@LaunchedEffect
                }

                if (isLogin.value == true) {

                    navController.navigate(Routes.CHAT_LIST) {

                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                    }

                } else {

                    navController.navigate(Routes.LOGIN) {

                        popUpTo(Routes.SPLASH) {
                            inclusive = true
                        }
                    }
                }
            }
        }

        // 🔹 LOGIN SCREEN
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { phone ->
                    navController.navigate("${Routes.CHAT_LIST}")
                },
                onRegSuccess = { phone ->
                    navController.navigate("${Routes.REGISTER}")
                }
            )
        }

        composable(Routes.REGISTER) {
//             val authViewModel: AuthViewModel = viewModel()

            RegisterScreen(
                viewModel = authViewModel,  // same instance, has the data

                onLoginSuccess = { data ->

                    navController.navigate(Routes.OTP)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }




        composable(Routes.OTP) {

            // ⚠️ IMPORTANT: SAME ViewModel INSTANCE
            val viewModel: AuthViewModel = viewModel()

            val user = viewModel.userData

            Log.i("OTP_SCREEN", "User = $user")

            OtpScreen(
                viewModel = authViewModel,
                onBack = { navController.popBackStack() },
                onOtpSuccess = {
                    navController.navigate(Routes.CHAT_LIST)
                }
            )
        }

        // 🔹 CHAT LIST SCREEN
        composable(Routes.CHAT_LIST) {
            ChatListScreen(
                onChatClick = { name ->
                    navController.navigate("${Routes.CHAT_DETAIL}/$name")
                },
                onSearchClick = { ->
                    navController.navigate("${Routes.SEARCH_USER}")
                },
                onSettingsClick = {
                    navController.navigate("${Routes.SETTING}")
                }
            )
        }

        composable("${Routes.CHAT_DETAIL}/{name}") { backStack ->

            val name = backStack.arguments?.getString("name") ?: ""

            ChatScreen(
                name = name,
                onBack = { navController.popBackStack() }
            )
        }
        composable("${Routes.SEARCH_USER}") { backStack ->

//            val name = backStack.arguments?.getString("name") ?: ""

            SearchUser(
                onItemClick = {
                    navController.navigate("${Routes.CHAT_DETAIL}/userId")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("${Routes.SETTING}") {

            SettingScreen(
                onBack = { navController.popBackStack() },
                onSuccess = { phone ->
                    navController.navigate("${Routes.LOGIN}/$phone")
                }
            )
        }


        // 🔹 Settings
        composable(Routes.SETTING) {
            SettingScreen(
                onBack = { navController.popBackStack() },
                onSuccess = { action ->

                    when (action) {
                        "profile" -> {
                            navController.navigate(Routes.PROFILE)
                        }

                        "theme" -> {
                            // handle theme
                        }

                        "logout" -> {

                            val pref = UserPreferences(context)

                            CoroutineScope(Dispatchers.Main).launch {

                                pref.logout()

                                navController.navigate(Routes.LOGIN) {
                                    popUpTo(0) {
                                        inclusive = true
                                    }
                                    launchSingleTop = true
                                }

                            }
                        }
                    }
                }
            )
        }

        // 🔹 Edit Profile
        composable(Routes.PROFILE) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onSuccess = {
                    navController.navigate(Routes.EDIT_PROFILE)
                }
            )
        }

        // 🔹 Edit Profile
        composable(Routes.EDIT_PROFILE) {
            EditProfileScreen(
                onbBack = { navController.popBackStack() },
                onSuccessResult = {
                    navController.popBackStack()
                }
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun NavPreview() {
    val navController = rememberNavController()

    AppNavGraph(navController = navController)
}