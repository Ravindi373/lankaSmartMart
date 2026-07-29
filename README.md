# LankaSmartMart

A native Android e-commerce app built for a Sri Lankan supermarket chain with branches in Colombo Fort, Maharagama, Gampaha, and Kandy. LankaSmartMart replaces legacy phone-order workflows with an offline-first mobile marketplace, giving customers a reliable 24/7 digital storefront even in low-connectivity areas.

## Features

- **Multi-role authentication** - Separate Customer and Admin experiences with persistent session management
- **Product discovery** - Browse Groceries, Household, Personal Care, and Stationery categories, or use keyword search across all products
- **Persistent shopping cart** - Real-time price sync with increment/decrement controls
- **Multi-step checkout** - Card and Cash on Delivery (CoD) payment support
- **Nearest-branch delivery** - Uses device GPS and the Haversine formula to calculate and map the closest branch (via osmdroid)
- **Digital receipts** - Automatic PDF receipt generation for every order
- **Order history** - View and revisit past orders
- **Light/Dark mode** - Full theming support across all screens
- **Offline-first** - Core functionality works without an active internet connection, backed by a local SQLite database

## Tech Stack

| Category | Technology |
|---|---|
| Language | Java (JDK 17) |
| IDE | Android Studio Ladybug (2024.2.1) |
| Database | SQLite (SQLiteOpenHelper) |
| UI | Material Design 3 |
| Maps | osmdroid (OpenStreetMap) |
| Image Loading | Glide (v4.16.0) |
| Location | FusedLocationProviderClient |
| PDF Generation | Android PdfDocument API |
| Build System | Gradle (Kotlin DSL) |

## Architecture

The app follows the **MVC pattern**:
- **Model** - POJO layer (`Product`, `CartItem`, `Order`) for data encapsulation
- **View** - XML-based Material Design 3 layouts
- **Controller** - Activities and custom adapters bridging SQLite logic with the UI

### Database Schema

- `users` - Secure credential storage
- `products` - Inventory metadata
- `cart` - In-progress cart items
- `orders` - Completed order history
- `order_items` - Relational mapping between orders and products

## App Flow

1. **Launch & Auth** - Splash screen → session check → Login/Signup
2. **Discovery** - Browse categories or search products
3. **Cart & Checkout** - Add to cart → confirm delivery address → choose payment method
4. **Order Completion** - Order saved to history → PDF receipt generated automatically

## Getting Started

### Prerequisites
- Android Studio Ladybug (2024.2.1) or newer
- JDK 17
- An Android device/emulator running a compatible API level

### Setup
```bash
git clone https://github.com/Ravindi373/lankaSmartMart.git
cd lankaSmartMart
```
Open the project in Android Studio, let Gradle sync, then run on an emulator or physical device.

### Build a release APK/AAB
```bash
./gradlew assembleRelease   # APK
./gradlew bundleRelease     # AAB (for Play Store)
```

## Design

[View Prototype →](#) <!-- (https://www.figma.com/proto/AXwbNTTAJOWUvaS45fsnwb/Untitled?node-id=2-9&p=f&t=8L3ZC3glbSebmhIA-1&scaling=scale-down&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=1%3A7) -->


## Author

Ravindi Ayodhya
