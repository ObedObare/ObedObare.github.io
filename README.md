# Lumina Studios — Android App

Kenya's premier photography booking platform.

## Requirements
- Android Studio Hedgehog or newer
- JDK 17+
- Android SDK 35 (target), SDK 26 (minimum)

## Setup

1. Open Android Studio
2. File → Open → select the `LuminaStudios` folder
3. Let Gradle sync finish
4. Run on emulator (Pixel 6 API 33+) or physical device

## Screens
| Screen | Route | Description |
|--------|-------|-------------|
| Splash | `splash` | Animated logo with auto-navigate |
| Onboarding | `onboarding` | 3-page swipeable intro |
| Login | `login` | Sign in / sign up with M-Pesa option |
| Home | `home` | Discover photographers across Kenya |
| Photographer Profile | `photographer/{id}` | Stats, portfolio preview, packages |
| Portfolio Grid | `portfolio/{id}` | Full photo grid with filters |
| Booking Form | `booking/{id}` | 2-step session booking + payment |
| My Bookings | `mybookings` | All bookings with status |
| Chat | `chat/{bookingId}` | Real-time messaging with photographer |
| Deliverables Gallery | `gallery/{bookingId}` | Download/view delivered photos |

## Tech Stack
- **Kotlin** — primary language
- **Jetpack Compose** — declarative UI
- **Navigation Compose** — type-safe routing
- **Coil** — image loading
- **Material 3** — design system

## Localization
- Currency: Kenyan Shilling (KES)
- Phone numbers: +254 format
- Locations: Nairobi, Mombasa, Kisumu, Nakuru, and 40+ other Kenyan locations
- Payment: M-Pesa, Visa/Mastercard, Bank Transfer (Equity, KCB, Co-op)

## License
MIT © Lumina Studios Kenya 2025
