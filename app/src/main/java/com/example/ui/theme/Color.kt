package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Authentic 3x-ui Modern Palette (Ant Design 5 / 3x-ui v2.x)
val CyanPrimary = Color(0xFF1677FF)         // 3x-ui Ant Design Primary Blue
val CyanPrimaryDark = Color(0xFF0958D9)     // Hover / Pressed Blue
val CyanPrimaryLight = Color(0xFF4096FF)    // Light Accent Blue

// 3x-ui Status Badges & Accents
val MintSecondary = Color(0xFF52C41A)       // 3x-ui Status Online / Active Green
val MintSecondaryDark = Color(0xFF389E0D)
val AmberAccent = Color(0xFFFAAD14)         // 3x-ui Warning / Expiry Amber
val RedAccent = Color(0xFFFF4D4F)           // 3x-ui Danger / Offline Red

// 3x-ui Dark Theme Surfaces
val SlateBackgroundDark = Color(0xFF0E141E) // 3x-ui Deep Background
val SlateSurfaceDark = Color(0xFF161E2C)    // 3x-ui Card / Panel Surface
val SlateSurfaceVariantDark = Color(0xFF1F293B) // 3x-ui Table & Sub-container
val SlateCardDark = Color(0xFF161E2C)
val BorderColorDark = Color(0xFF253247)     // 3x-ui Subtle Card Borders

// Light Theme Equivalents
val SlateBackgroundLight = Color(0xFFF0F2F5)
val SlateSurfaceLight = Color(0xFFFFFFFF)
val SlateSurfaceVariantLight = Color(0xFFF5F7FA)
val SlateCardLight = Color(0xFFFFFFFF)

// Text Colors
val TextPrimaryDark = Color(0xFFFFFFFF)
val TextSecondaryDark = Color(0xFF8C9BA5)
val TextPrimaryLight = Color(0xFF141414)
val TextSecondaryLight = Color(0xFF6B7280)

// Theme-aware status accents.
// The base accents above are tuned for dark surfaces: on a light surface they drop to
// ~1.7-3.3:1 contrast, which is unreadable for 11-12sp badge text. These variants keep
// every status text at >= 4.5:1 on its own 16-18% tinted background.
val GreenAccentLight = Color(0xFF146C2E)
val AmberAccentLight = Color(0xFF874D00)
val RedAccentLight = Color(0xFFB42318)
val BlueAccentLight = Color(0xFF0958D9)

val RedAccentDark = Color(0xFFFF7875)
val BlueAccentDark = Color(0xFF69B1FF)
