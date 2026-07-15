# Little Green Eats

Shrink food waste, fill your wallet.

Little Green Eats lets you pre-book surplus food from bakeries, hawker stalls and
cafes before it gets thrown out at closing time. Stalls list whatever they have
left at a discount, you book it, show the pickup code at the counter and pay there.

Since stalls can see pre-orders coming in, they also get a better feel for how much
to prepare the next day - less overproduction, less waste.

> Originally built as a school project in 2025. This repo is the rebuilt/expanded version.

## Features

- Onboarding with a name and dietary preference (halal / vegetarian)
- Browse 10 stalls with surplus food, sort by discount / closing time / distance / rating
- Filter by cuisine, favourites, halal, or veg options; search stalls, dishes and areas
- Discounted prices with live "x left" counts per item
- Favourite stalls you want to come back to
- Book a pickup slot, leave a note for the stall, get a collection code (pay at the stall)
- Bookings persist across restarts (DataStore), mark collected, rate 1-5 stars afterwards
- Impact page: meals rescued, money saved, estimated CO2 avoided, and an eco-level badge
- Notifications feed
- Light / dark / system theme toggle that sticks
- Stall-owner dashboard demo: the "analysis / reduced costs / reducing waste" story with a
  waste-per-day chart

## Tech

- Kotlin, Jetpack Compose (Material 3)
- MVVM with a single shared AndroidViewModel, Navigation Compose
- DataStore (Preferences) + kotlinx.serialization for local persistence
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
