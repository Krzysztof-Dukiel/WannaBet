# Backend – Reguły Bezpieczeństwa i Logika Serwerowa

Katalog przeznaczony na kod oraz konfigurację warstwy serwerowej (wybór technologii do uzupełnienia przez zespół: **Firebase** lub **Supabase**).

## Co powinno znaleźć się w tym katalogu

* **Dla Firebase:** `firestore.rules`, `firestore.indexes.json`, katalog `functions/` (Cloud Functions).
* **Dla Supabase:** katalog `migrations/` (schemat tabel SQL: `users`, `groups`, `group_members`, `bets`, `bet_options`, `wagers`, `bet_vetos`, `wallet_transactions`), polityki **Row Level Security (RLS)** oraz funkcje **RPC / Edge Functions**.

## Reguły krytyczne, które MUSZĄ być egzekwowane po stronie serwera

1. **Mechanika „Cel Nie Wie” (*Hidden Bet*):** Reguły odczytu muszą blokować dostęp do zakładu i powiadomień push osobie wskazanej jako `targetUserId` do momentu zmiany statusu zakładu na rozliczony.
2. **Zasada bezstronności twórcy:** Odrzucanie stawek (`wagers`), jeśli `userId == bet.creatorId`.
3. **Atomowe operacje na portfelu:** Sprawdzenie salda, pobranie stawki, wypłata puli *parimutuel*, prowizja twórcy (10–15%) oraz „kroplówka monet” muszą być wykonywane atomowo w transakcji bazodanowej z wpisem w `wallet_transactions`.
4. **Okno Weta:** Walidacja czasu zgłoszenia sprzeciwu (np. 30–60 s) względem czasu serwera oraz naliczanie statusu „Krętacz”.
