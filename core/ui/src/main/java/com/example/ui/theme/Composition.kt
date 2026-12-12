package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf

val LocalTypography = compositionLocalOf { phoneTypography }

val typography: Typography
    @Composable
    get() = rememberAppTypography(LocalScreenSize.current)

val LocalColorScheme = compositionLocalOf { LightColorScheme }

val colorScheme: ColorScheme
    @Composable
    @ReadOnlyComposable
    get() = LocalColorScheme.current

val LocalExtendedColorScheme = staticCompositionLocalOf { LightExtendedColorScheme }

val extendedColorScheme: ExtendedColorScheme
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColorScheme.current

val ColorScheme.extended: ExtendedColorScheme
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColorScheme.current

val LocalScreenSize = compositionLocalOf { ScreenSize.MOBILE }

val screenSize: ScreenSize
    @Composable
    get() = rememberScreenSize()

val LocalNavController =
    compositionLocalOf<NavHostController?> { error("No NavHostController Provided") }

val LocalSnackBarHost = compositionLocalOf<SnackbarHostState> { error("No SnackBar Host Provided") }

val snackBarHostState: SnackbarHostState
    @Composable
    get() = remember { SnackbarHostState() }

