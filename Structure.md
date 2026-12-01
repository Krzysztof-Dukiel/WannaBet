# WannaBet – Struktura Projektu i Architektura

Dokument opisuje docelową strukturę plików i folderów aplikacji mobilnej **WannaBet** (`com.wannabet.app`), opartą na założeniach produktowych z pliku [WannaBet.md](./WannaBet.md).

---

## 🛠 Stack Technologiczny

* **Język:** Kotlin (JVM 17)
* **UI:** Jetpack Compose (Material 3)
* **Architektura:** MVVM + Clean Architecture (podział *by feature* + współdzielone warstwy `domain` i `data`)
* **Asynchroniczność:** Kotlin Coroutines & Flow (`StateFlow` dla stanu UI, `Flow` dla strumieni danych)
* **Nawigacja:** Jetpack Navigation Compose
* **Pakiet bazowy:** `com.wannabet.app`
* **Lokalny cache:** *(do uzupełnienia przez zespół, docelowo Room DB)*
* **Backend / Baza w chmurze:** *(do uzupełnienia przez zespół: np. Firebase Firestore + Auth + Cloud Functions lub Supabase PostgreSQL + RLS + Edge Functions)*
* **Powiadomienia Push (Real-time):** *(do uzupełnienia przez zespół, np. Firebase Cloud Messaging – FCM)*
* **Dependency Injection:** *(do uzupełnienia przez zespół: Hilt lub Koin)*

---

## 📂 Drzewo Projektu

```text
WannaBet/
├── settings.gradle.kts                    # Konfiguracja repozytoriów i modułów Gradle (:app)
├── build.gradle.kts                       # Główny plik build Gradle (pluginy na poziomie projektu)
├── gradle.properties                      # Flagi kompilacji Gradle / Kotlin / AndroidX
├── gradle/
│   └── libs.versions.toml                 # Version Catalog – centralne zarządzanie wersjami bibliotek
├── backend/
│   └── README.md                          # Reguły bezpieczeństwa (RLS / Firestore Rules) i funkcje serwerowe
├── Structure.md                           # Ten dokument – opis architektury i struktury projektu
├── WannaBet.md                            # Założenia produktowe, mechaniki gry i opis widoków
└── app/
    ├── build.gradle.kts                   # Konfiguracja modułu :app (SDK, Compose, zależności)
    ├── proguard-rules.pro                 # Reguły R8/ProGuard dla buildów produkcyjnych
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml        # Uprawnienia (INTERNET, POST_NOTIFICATIONS), Activity, serwisy
        │   ├── res/
        │   │   └── values/
        │   │       ├── strings.xml        # Teksty zasobów Androida
        │   │       └── themes.xml         # Bazowy motyw okna aplikacji
        │   └── java/com/wannabet/app/
        │       ├── WannaBetApplication.kt # Klasa Application – inicjalizacja DI i kanałów powiadomień
        │       ├── MainActivity.kt        # Punkt wejścia UI – hostuje motyw i WannaBetNavHost
        │       │
        │       ├── core/                  # Elementy wspólne, niezależne od pojedynczego ekranu
        │       │   ├── designsystem/
        │       │   │   ├── theme/         # Theme.kt (docelowo też Color.kt, Type.kt – Material 3)
        │       │   │   └── components/    # Współdzielone komponenty UI (przyciski, badge portfela)
        │       │   ├── di/                # Moduły Dependency Injection (Hilt / Koin)
        │       │   ├── navigation/        # WannaBetNavHost.kt i definicje tras nawigacji
        │       │   ├── notifications/     # Obsługa FCM i kanałów powiadomień (nowe zakłady, okno weta)
        │       │   └── util/              # Wrappery błędów, formatowanie waluty/czasu, obsługa QR
        │       │
        │       ├── domain/                # Czysta logika biznesowa (niezależna od Androida i bazy)
        │       │   ├── model/             # Encje domenowe (User, Group, Bet, Wager, BetVeto, WalletTransaction...)
        │       │   ├── repository/        # Interfejsy repozytoriów (kontrakty danych)
        │       │   └── usecase/           # Reguły gry (parimutuel, weto, hidden bet, bailout)
        │       │
        │       ├── data/                  # Implementacja dostępu do danych (chmura + lokalny cache)
        │       │   ├── local/
        │       │   │   ├── AppDatabase.kt # Konfiguracja lokalnej bazy Room
        │       │   │   ├── dao/           # Interfejsy DAO (BetDao, GroupDao, WalletDao)
        │       │   │   └── entity/        # Encje tabel Room
        │       │   ├── remote/
        │       │   │   ├── datasource/    # Komunikacja z backendem (Firebase / Supabase)
        │       │   │   └── dto/           # Obiekty transferowe z API/chmury
        │       │   ├── mapper/            # Konwersje DTO <-> Room Entity <-> Domain Model
        │       │   └── repository/        # Implementacje interfejsów z domain/repository (SSOT / cache)
        │       │
        │       └── feature/               # Moduły widoków (*Screen.kt, *ViewModel.kt, components/)
        │           ├── onboarding/        # OnboardingScreen.kt, OnboardingViewModel.kt, components/
        │           ├── groups/            # GroupsScreen.kt, GroupsViewModel.kt, components/
        │           ├── feed/              # FeedScreen.kt, FeedViewModel.kt, components/
        │           ├── bet/
        │           │   ├── create/        # CreateBetScreen.kt, CreateBetViewModel.kt, components/
        │           │   ├── detail/        # BetDetailScreen.kt, BetDetailViewModel.kt, components/
        │           │   └── veto/          # BetVetoScreen.kt, BetVetoViewModel.kt, components/
        │           ├── challenges/        # ChallengesScreen.kt, ChallengesViewModel.kt, components/
        │           └── profile/           # ProfileScreen.kt, ProfileViewModel.kt, components/
        │
        ├── test/java/com/wannabet/app/    # Testy jednostkowe JVM (domain/usecase/, feature/)
        └── androidTest/java/com/wannabet/app/ # Testy instrumentowane UI (Compose) i lokalnej bazy (Room)
```

---

## 🧭 Szczegółowy Opis Katalogów i Odpowiedzialności

### 1. Poziom główny i konfiguracja Gradle
* **`settings.gradle.kts` / `build.gradle.kts` / `gradle.properties`** – konfiguracja projektu Android/Gradle oraz modułu `:app`.
* **`gradle/libs.versions.toml`** – centralny katalog wersji bibliotek (Version Catalog). Osoba dobierająca stack (Room, Hilt/Koin, Firebase/Supabase, QR) dopisuje tutaj wersje i artefakty.
* **`app/build.gradle.kts`** – ustawienia kompilacji (`namespace = "com.wannabet.app"`, `compileSdk = 35`, `minSdk = 26`), aktywacja Compose oraz zależności modułu.
* **`backend/`** – miejsce na kod i reguły po stronie serwera (np. `firestore.rules` + Cloud Functions albo migracje SQL Supabase + polityki RLS + funkcje RPC). Krytyczne reguły gry (**Hidden Bet**, blokada obstawiania przez twórcę, atomowe transakcje portfela i czas Okna Weta) muszą być weryfikowane po stronie serwera, a nie wyłącznie w aplikacji mobilnej.

---

### 2. Warstwa `core/` (Wspólna infrastruktura aplikacji)
Zawiera wyłącznie kod reużywalny w wielu modułach, bez specyficznej logiki pojedynczego ekranu.

* **`core/designsystem/theme/`** – definicje kolorów (`Color.kt`), typografii (`Type.kt`) i motywu Material 3 (`Theme.kt`) dostosowane do czytelności w imprezowym, słabo oświetlonym otoczeniu.
* **`core/designsystem/components/`** – bezstanowe, reużywalne komponenty UI używane na wielu ekranach (np. `WannaBetButton`, `WalletBalanceBadge`, karty, paski postępu).
* **`core/di/`** – konfiguracja wstrzykiwania zależności podzielona na moduły:
  * `AppModule.kt` – dispatchery Coroutines, zegar, menedżer powiadomień.
  * `DataModule.kt` – instancje bazy Room, klienta chmury (Firebase/Supabase) i implementacje repozytoriów.
  * `DomainModule.kt` – powiązania UseCase'ów (jeśli wymagane przez wybrany framework DI).
* **`core/navigation/`** – centralna nawigacja Compose:
  * `WannaBetRoute.kt` – definicje wszystkich ścieżek ekranów i parametrów (`groupId`, `betId`).
  * `WannaBetNavHost.kt` – główny graf łączący ekrany z `feature/`.
* **`core/notifications/`** – obsługa powiadomień push (FCM):
  * `NotificationChannelManager.kt` – rejestracja kanałów Androida (`nowe zakłady`, pilne `Okno Weta`, `wyzwania 1 na 1`).
  * `WannaBetMessagingService.kt` – odbiór i routing wiadomości push z backendu.
* **`core/util/`** – drobne, czyste narzędzia pomocnicze:
  * `AppResult.kt` – jednolity typ wyniku operacji (`Success` / `Error`).
  * `CurrencyFormatter.kt` – formatowanie wirtualnych monet.
  * `DateTimeFormatter.kt` – formatowanie odliczania czasu do zamknięcia zakładu / końca weta.
  * `QrCodeHelper.kt` – budowanie i parsowanie payloadów zaproszeń QR (`wannabet://join/...`).

---

### 3. Warstwa `domain/` (Serce logiki biznesowej)
**Zasada:** Kod w `domain/` jest czystym Kotlinem — **nie importuje** klas Androida (`Context`, `View`), Jetpack Compose, Room ani SDK backendu. Dzięki temu jest szybki i prosty w testach jednostkowych.

* **`domain/model/`** – czyste modele domenowe odpowiadające głównym bytom z [WannaBet.md](./WannaBet.md):
  * `User.kt`, `Badge.kt` – tożsamość gracza i odznaki (*Wyrocznia*, *Ryzykant*, *Krętacz*).
  * `Group.kt`, `GroupMember.kt` – grupy znajomych, role i izolowane saldo portfela w danej grupie.
  * `Bet.kt`, `BetOption.kt` – definicja zakładu (typ, status, opcja *Hidden Bet*, prowizja twórcy) i warianty odpowiedzi.
  * `Wager.kt` – pojedyncza stawka postawiona przez gracza.
  * `BetVeto.kt` – sprzeciw zgłoszony podczas Okna Weta.
  * `WalletTransaction.kt` – wpis w historii przepływu wirtualnej waluty.
  * `Challenge.kt` – bezpośrednie wyzwanie 1 na 1 (*Quick Challenge*).
* **`domain/repository/`** – wyłącznie **interfejsy** (kontrakty) definiujące, jakie dane są potrzebne logice biznesowej (`AuthRepository`, `UserRepository`, `GroupRepository`, `BetRepository`, `WalletRepository`, `ChallengeRepository`).
* **`domain/usecase/`** – pojedyncze, testowalne reguły biznesowe gry:
  * `CalculateParimutuelOddsUseCase.kt` – wyliczanie dynamicznych kursów i procentowych szans w puli *parimutuel* po potrąceniu prowizji twórcy (10–15%).
  * `CreateBetUseCase.kt` – walidacja pytania, minimalnej liczby wariantów i parametrów zakładu.
  * `PlaceWagerUseCase.kt` – egzekwowanie zasady bezstronności (twórca nie obstawia własnego zakładu), kontrola statusu i salda.
  * `ResolveBetUseCase.kt` – weryfikacja uprawnień twórcy i otwarcie Okna Weta.
  * `SubmitVetoUseCase.kt` – walidacja zgłoszenia sprzeciwu w aktywnym Oknie Weta.
  * `CheckBailoutEligibilityUseCase.kt` – sprawdzanie prawa do „kroplówki monet” przy zerowym saldzie.
  * `FilterHiddenBetsUseCase.kt` – dodatkowa ochrona widoczności zakładów *Hidden Bet* („Cel Nie Wie”) na poziomie klienta.

---

### 4. Warstwa `data/` (Dostęp do danych, chmura i cache)
Implementuje kontrakty z `domain/repository/` i odpowiada za synchronizację chmury (Single Source of Truth) z lokalnym cache.

* **`data/local/`** – warstwa lokalnego cache (docelowo **Room DB**):
  * `AppDatabase.kt` – definicja bazy danych i wersji migracji.
  * `dao/` – zapytania SQL (`BetDao`, `GroupDao`, `WalletDao`).
  * `entity/` – encje tabel lokalnych (`BetEntity`, `GroupEntity`, `WalletTransactionEntity`).
* **`data/remote/`** – warstwa sieciowa / chmurowa (Firebase lub Supabase):
  * `datasource/` – źródła danych (`AuthRemoteDataSource`, `BetRemoteDataSource`, `GroupRemoteDataSource`, `WalletRemoteDataSource`).
  * `dto/` – modele serializacji sieciowej (`UserDto`, `GroupDto`, `BetDto`), odseparowane od modeli domenowych.
* **`data/mapper/`** – funkcje rozszerzające mapujące `DTO ↔ Entity ↔ Domain` (`UserMapper.kt`, `GroupMapper.kt`, `BetMapper.kt`). Zapobiega to wyciekaniu struktur bazy/API do UI.
* **`data/repository/`** – konkretne implementacje interfejsów z `domain/repository/` (`*RepositoryImpl.kt`), które łączą źródło zdalne z lokalnym cache i zwracają dane w postaci `Flow` lub `AppResult`.

---

### 5. Warstwa `feature/` (Ekrany i przepływy użytkownika)
Każdy pakiet w `feature/` odpowiada za jeden spójny ekran lub podproces i ma jednolitą strukturę wewnętrzną:
* **`*Screen.kt`** – wyłącznie widok Jetpack Compose: renderuje stan z `UiState` i przekazuje zdarzenia użytkownika (kliknięcia, wpisy) do `ViewModel` lub callbacków nawigacyjnych. Brak logiki biznesowej i bezpośrednich zapytań do bazy.
* **`*ViewModel.kt`** – zarządza stanem ekranu (`StateFlow<*UiState>`), wywołuje `UseCase` z warstwy `domain/` i mapuje wyniki na stan UI.
* **`*UiState.kt`** – niemutowalny (`data class`) opis całego stanu widoku.
* **`components/`** – komponenty UI specyficzne **tylko** dla tego jednego ekranu (komponenty współdzielone trafiają do `core/designsystem/components/`).

Podział modułów w `feature/`:
* **`feature/onboarding/`** – Ekran startowy: wybór nicku, awatara, wejście bez hasła (Anonymous Auth) i opcjonalne powiązanie z Google.
* **`feature/groups/`** – Zarządzanie paczkami znajomych, lista grup, wpisywanie kodu zaproszenia oraz generowanie/skanowanie kodów QR.
* **`feature/feed/`** – Ekran główny grupy: aktualny stan portfela, lista zakładów na żywo (statusy: *Otwarty*, *Okno Weta*, *Rozliczony*), przycisk szybkiego tworzenia zakładu `(+)`.
* **`feature/bet/create/`** – Kreator zakładu: pytanie, typ (Binarny / Wielowariantowy / Czasowy), wybór celu, przełącznik „Ukryj przed celem” (*Hidden Bet*) i czas zamknięcia.
* **`feature/bet/detail/`** – Szczegóły zakładu i obstawianie: rozkład puli *parimutuel*, suwak i szybkie przyciski stawek (`50`, `100`, `ALL IN`), czat i reakcje.
* **`feature/bet/veto/`** – Widok Weryfikacji i Weta: alert o wskazaniu zwycięzcy przez twórcę, wizualny pasek odliczania (30–60 s) i przycisk zgłoszenia sprzeciwu.
* **`feature/challenges/`** – Wyzwania bezpośrednie 1 na 1 (*Quick Challenges*) między graczami w grupie.
* **`feature/profile/`** – Profil gracza: bilans wygranych/przegranych, ROI, zdobyte odznaki (w tym karny *Krętacz*), znajomi i ustawienia konta.

---

### 6. Testy (`src/test/` i `src/androidTest/`)
* **`app/src/test/java/com/wannabet/app/`** – szybkie testy jednostkowe uruchamiane na JVM bez emulatora:
  * `domain/usecase/` – testy kluczowych mechanik gry (np. `CalculateParimutuelOddsUseCaseTest.kt`, testy weta, bezstronności twórcy, *Hidden Bet*, bankructwa).
  * `feature/` – testy ViewModeli (zmiany `StateFlow`).
* **`app/src/androidTest/java/com/wannabet/app/`** – testy UI Jetpack Compose oraz testy integracyjne lokalnej bazy Room na urządzeniu/emulatorze.

---

## 🔄 Kierunek Zależności między Warstwami

```text
feature (UI / ViewModel) ──▶ domain (Model / UseCase / Repository Interfaces) ◀── data (Room / Remote / Repo Impl)
         │                                                                                  │
         └──────────────────────────────▶ core (Theme / Navigation / Util / DI) ◀───────────┘
```

* `feature` nigdy nie odwołuje się bezpośrednio do `data` (korzysta wyłącznie z `domain`).
* `domain` nie zna szczegółów `data` ani `feature`.
* `data` implementuje interfejsy zdefiniowane w `domain/repository`.

---

## ✅ Checklist dla osoby uzupełniającej stack technologiczny

Miejsca oznaczone komentarzami `TODO` do uzupełnienia po podjęciu decyzji o backendzie i DI:
1. **`gradle/libs.versions.toml` i `app/build.gradle.kts`** – dodać zależności Room, DI (Hilt lub Koin), klienta chmury (Firebase lub Supabase), FCM oraz biblioteki QR.
2. **`core/di/` + `WannaBetApplication.kt`** – skonfigurować moduły DI.
3. **`data/local/`** – dodać adnotacje Room (`@Database`, `@Dao`, `@Entity`).
4. **`data/remote/` + `data/repository/`** – zaimplementować źródła danych i zastąpić zaślepki w `*RepositoryImpl.kt`.
5. **`core/notifications/` + `AndroidManifest.xml`** – podpiąć serwis FCM.
6. **`backend/`** – wdrożyć reguły bezpieczeństwa (w szczególności serwerową ochronę *Hidden Bet*, atomowe transakcje portfela i walidację Okna Weta).
