# WannaBet Opis

# WannaBet – Podsumowanie Założeń Projektu, Architektury i Widoków

---

## 1. Czym jest WannaBet? (Idea i Cel)

**WannaBet** to mobilna aplikacja typu *social micro-betting / party prediction game* stworzona z myślą o grupach znajomych, imprezach i wspólnych wyjściach.

- **Kluczowy mechanizm:** Uczestnicy obstawiają zachowania innych osób, wydarzenia na żywo lub podejmują wyzwania 1 na 1 za pomocą wirtualnych monet (brak prawdziwych pieniędzy, pełna legalność i bezpieczeństwo).

- **Zasada zerowego tarcia:** Minimalna bariera wejścia – start bez konieczności podawania hasła czy e-maila (anonimowe logowanie, szybkie dołączanie kodem/QR).

- **Emocje i dynamika:** Błyskawiczne zakłady, dynamicznie przeliczane kursy (pula parimutuel), mechanika dyskrecji oraz wbudowane zabezpieczenia przed oszustwami.

---

## 2. Kluczowe Zasady i Mechaniki Gry

### A. Rola Gracza-Bukmachera (Twórcy Zakładu)

- Każdy gracz może stworzyć zakład w grupie (np. *„Czy Bartek zbije dzisiaj szklankę?”*).

- **Zasada bezstronności:** Twórca zakładu **nie może** sam stawiać monet na warianty we własnym zakładzie.

- **Prowizja twórcy:** Jako nagrodę za animowanie gry twórca otrzymuje prowizję (10–15%) z wygranej puli.

### B. Mechanika „Cel Nie Wie” (Hidden Bet)

- Zakład może być ukryty przed osobą, której dotyczy (brak powiadomień, brak widoczności w feedzie tej osoby).

- Treść zakładu i zakłady innych graczy zostają ujawnione dopiero w momencie rozstrzygnięcia, gwarantując naturalne reakcje i zabawę.

### C. System Weryfikacji, Rozstrzygania i Weto

- **Rozstrzygnięcie:** Twórca zakładu wybiera zwycięski wariant.

- **Okno Weta (np. 30–60 sekund):** Gracze mają czas na zgłoszenie sprzeciwu, jeśli twórca próbuje manipulować wynikiem.

- **Odznaka „Krętacz”:** Odrzucenie uczciwego wyniku lub notoryczne oszustwa skutkują publicznym karnym statusem w grupie i utratą prowizji.

### D. Ekonomia Portfela i Waluta

- Wirtualne monety przypisane do konkretnej grupy (brak przelewania środków między różnymi paczkami znajomych).

- **Ochrona przed bankructwem:** Gracz z zerowym stanem konta otrzymuje automatyczną „zapomogę” (kroplówkę monet), aby nie odpadał z zabawy.

---

## 3. Planowana Architektura Widoków (Frontend Blueprint)

Aplikacja opiera się na przejrzystym, jednopoziomowym interfejsie przystosowanym do obsługi jedną ręką w głośnym/imprezowym otoczeniu:

1. **Ekran Startowy / Onboarding:**

- Wybór pseudonimu (Nick), awatara, szybkie wejście (Firebase Anonymous Auth).

- Opcjonalne późniejsze powiązanie z kontem Google.

2. **Ekran Główny / Feed Grupy (Dashboard Zakładów):**

- Aktualny stan portfela monet w danej grupie.

- Lista aktywnych zakładów:

- Karty zakładów na żywo (z odliczanym czasem, aktualną pulą i kursami).

- Status zakładu: *Otwarty do typowania*, *W trakcie weryfikacji (Okno weta)*, *Rozliczony*.

- Przycisk szybkiej akcji (+): Stwórz Zakład.

3. **Kreator Zakładu (Bet Flow Modal / Screen):**

- Pole pytania/zdarzenia.

- Typ zakładu: Binarne (Tak / Nie), Wielowariantowe, Czasowe.

- Wybór obserwowanego celu (opcja „Ukryj przed celem”).

- Czas trwania / zamknięcia przyjmowania stawek.

4. **Ekran Szczegółów Zakładu & Obstawiania:**

- Rozkład puli parimutuel (procentowe szanse, potencjalna wygrana).

- Suwak / szybkie przyciski stawek (np. 50, 100, ALL IN).

- Czat / reakcje do zakładu.

5. **Widok Weryfikacji i Weta:**

- Alert o rozstrzygnięciu przez twórcę.

- Wizualny zegar weta (pasek postępu) z opcją zgłoszenia sprzeciwu.

6. **Profil Gracza, Znajomi i Statystyki:**

- Bilans wygranych/przegranych, ROI, odznaki (np. *Wyrocznia*, *Ryzykant*, *Krętacz*).

- Wyzwania bezpośrednie 1 na 1 (Quick Challenges).

- Zarządzanie grupami i generowanie kodów / kodów QR zaproszeń.

---

## 4. Stack Technologiczny i Architektura Danych

- **Aplikacja Mobilna:** Android Natywny (Kotlin + Jetpack Compose).

- **Backend & Baza:** Chmura (Firebase Firestore / Supabase) jako Single Source of Truth + lokalny cache (Room DB).

- **Komunikacja w Czasie Rzeczywistym:** Powiadomienia push (Firebase Cloud Messaging - FCM) do natychmiastowego powiadamiania o nowych zakładach i oknie weta.

- **Główne Tabele Bazy Danych:**

- `users` – tożsamość i profil gracza.

- `groups` & `group_members` – grupy znajomych, role i salda portfeli.

- `bets` & `bet_options` – definicje zakładów, stany i warianty odpowiedzi.

- `wagers` – poszczególne zakłady/stawki graczy.

- `bet_vetos` – zgłoszone sprzeciwy w oknie weta.

- `wallet_transactions` – pełna historia przepływu wirtualnej waluty.