package com.sdec.sitcaucamobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sdec.sitcaucamobile.presentation.navigation.AppNavigation
import com.sdec.sitcaucamobile.ui.theme.SITCaucaMobileTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            SITCaucaMobileTheme {

                AppNavigation()

            }

        }

    }

}