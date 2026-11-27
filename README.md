# Shadow Tournament BD — Android starter

Native Android starter (Kotlin + Jetpack Compose) for a Free Fire tournament organizer app.

## Current starter
- Dark purple/black gaming-themed home screen
- Solo, Duo, Squad, BR Match, Clash Squad, Katana vs Katana categories
- Tournament cards and bottom navigation
- Tournament detail dialog with join-flow demo
- Login/register UI demo and wallet/payment method display
- Firebase-ready project structure placeholder

## Build
1. Open this project in Android Studio (recent stable version).
2. Let Gradle sync.
3. Run on an Android emulator/device.

## Backend setup (required for production)
This starter is currently a UI/demo scaffold. Before production:
- Create a Firebase project.
- Add an Android app with package `com.shadowtournamentbd.app`.
- Download `google-services.json` to `app/`.
- Configure Firebase Authentication (email/password) and Firestore.
- Implement backend-enforced authorization rules and server-side tournament validation.
- Use a payment provider's official merchant integration and verify transactions server-side. Never collect payment PINs, OTPs, or banking credentials in this app.
- Configure private admin/creator data so it is never exposed in public queries.
- Have an adult/legal operator review payment, prize, and tournament rules before launch.

## Suggested Firestore collections
- `users/{uid}`: public player profile fields only
- `tournaments/{tournamentId}`: match mode, status, schedule, slots, entry fee, visibility
- `registrations/{registrationId}`: tournamentId, uid, team/member data, payment status
- `rounds/{roundId}`: tournamentId, round number, status
- `results/{resultId}`: tournamentId, roundId, ranking, points

Do not store admin phone numbers or payment credentials in public documents.

## Build an APK using only an Android phone (GitHub Actions)
1. Extract this ZIP on your phone.
2. In Chrome, create a GitHub account and a new **public or private** repository named `ShadowTournamentBD`.
3. Upload the extracted project contents to the repository root (include the `.github` folder; enable showing hidden files in your file manager if needed).
4. Open the repository's **Actions** tab. If prompted, enable Actions.
5. Select **Build Android APK** and tap **Run workflow** (or push to `main` to trigger it).
6. When the run finishes green, open the run, scroll to **Artifacts**, and download `Shadow-Tournament-BD-debug-apk`.
7. Extract the artifact ZIP; inside is `app-debug.apk`. Android may ask you to allow installs from your browser/files app.

This produces a debug APK for testing only. It is not a production release. The app's backend, authentication, database, admin tools and real payment processing still need implementation and security review.
