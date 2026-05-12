# Celebration Organization 

## Overview 
Naša web aplikacija je web aplikacija koja omogućava
korisnicima registraciju, prijavu/auth i 
pristup sistemu na osnovu dodijeljenih privilegija
i nivoa pristupa.

Applikacija ima uključen i implementiran
user management tj. integrisan ***User Management***
sistem.


---
## Authentication
Aplikacije će posjedovati u kontekstu authentikacije
sljedeće funkcionalnosti:
- Login 
- Register
- Dashboard kojem korisnici pristupaju nakon uspješne authentikacije
- Logout

---
## Authorization & Access Level 
Aplikacija će koristiti role-based access controls
(RBAC) model.

### Privileged / Roles
Postoje tri nivoa pristupa:
1. client
2. manager
3. administrator

Svaka rola posjeduje različite privilegije i nivo pristupa
sistemu.

---
# User Management
Aplikacija sadrži interno implementiran **User Mgm**

Korisnici će moći:
- registrovati novi nalog
- Prijaviti se u sistem
- Odjaviti se iz sistema
- Pristupati funkcionalnostima u skladu sa svojim rolama

---
# Dashboard 
Nakon uspješne auth/prijave korisnik će biti preusmjeren
na Dashboard.

Dashboard prikazuje informacije i funkcionalnosti dostupne korisniku na osnovu njegove role(RBAC).

---
# UI / Fronted 
Polaznici trebaju implementirati i vježbati
- HTML
- CSS
- Form Design
- Responsive Layout


--- 
# Backend - Servlet/JSP
Java Server Page koja liči na HTML, ali je to ipak 
backend tehnologija koja ima za cilj generisati u response
HTML page.

JSP page nije ništa drugo nego Java Servlet(prikrivena).
1. index.jsp ---translacije--> indexServlet.java ---compile---> indexServlet.class
2. DispatcherServlet MVC - preteča Spring MVC

---
# Baza Podataka
### EJB Enterprise Java Bean 
EJB su obične Java klase koje moraju zadovoljiti 
specifične uslove i dio su Jakarta EE spec.

U ovim klasama će biti sva interakcija sa bazom MySQL podešena.

### MySQL


