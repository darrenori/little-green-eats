# Little Green Eats

Shrink food waste, fill your wallet.

Little Green Eats lets you pre-book surplus food from bakeries, hawker stalls and
cafes before it gets thrown out at closing time. Stalls list whatever they have
left at a discount, you book it, show the pickup code at the counter and pay there.

Since stalls can see pre-orders coming in, they also get a better feel for how much
to prepare the next day - less overproduction, less waste.

## Features

- Browse stalls with surplus food near you, filter by cuisine or search by area
- Discounted prices with live "x left" counts per item
- Book a pickup slot and get a collection code (no payment in app, pay at the stall)
- Track your bookings and mark them collected
- Impact page: meals rescued, money saved and estimated CO2 avoided

## Tech

- Kotlin, Jetpack Compose (Material 3)
- MVVM with a single shared ViewModel, Navigation Compose
- Sample data is hardcoded for now, backend integration is the next step

## Running it

Open the project in Android Studio and run the `app` configuration, or:

```
./gradlew assembleDebug
```

Needs JDK 11+ and an Android SDK with API 35.

## Roadmap

- [ ] Real backend + stall owner app for listing surplus
- [ ] Login / accounts
- [ ] Push notification when a favourite stall lists items
- [ ] Map view
