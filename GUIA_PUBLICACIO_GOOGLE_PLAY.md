# Infografia de Publicacio - Google Play Console (2026)

## Cami complet per publicar una app Android a Google Play

---

## 1. Generacio de l'AAB (Android App Bundle)

**Que es l'AAB?**
L'Android App Bundle (.aab) es el format de publicacio modern que substitueix l'APK classic. Google Play utilitza l'AAB per generar APKs optimitzats per a cada dispositiu (Dynamic Delivery), reduint la mida de la descarrega.

**Com generar-lo:**
- Android Studio -> Build -> Generate Signed App Bundle
- Seleccionar "Android App Bundle"
- Signar amb el Keystore (veure punt 6)

**Signatura de l'app:**
Tota app ha d'estar signada digitalment abans de publicar-se. Google Play utilitza "Play App Signing": tu signes l'AAB amb la teva clau de pujada (upload key) i Google resigna l'app amb la clau de signatura de l'app per a la distribucio final.

---

## 2. Assets Visuals Obligatoris

| Asset                | Mida              | Notes                                      |
|----------------------|-------------------|--------------------------------------------|
| Icona de l'app       | 512 x 512 px      | PNG de 32 bits, fons opac, sense cantonades |
| Feature Graphic      | 1024 x 500 px     | Banner promocional que apareix a la fitxa   |
| Captures de pantalla | Min. 2, max. 8     | Minim 320px, maxim 3840px per costat        |
|                      |                   | Format: JPEG o PNG de 24 bits              |
|                      |                   | Cal captures per a telefon (obligatori)     |
|                      |                   | Opcional: tablet 7", tablet 10", Wear OS   |

---

## 3. La Regla dels 20 Testers

**En que consisteix?**
Des de 2023, Google exigeix que totes les apps noves passin per un periode de proves tancades (Closed Testing) abans de poder publicar en produccio.

**Requisits:**
- Crear una pista de proves tancades (Closed Testing Track)
- Afegir un minim de **20 testers** (comptes de Gmail reals)
- Els testers han d'**instal-lar l'app** i **provar-la activament** durant un minim de **14 dies consecutius**
- Despres d'aquests 14 dies, es desbloqueja l'opcio de sol-licitar acces a produccio

**Per que?**
Google vol assegurar que les apps noves tinguin un minim de qualitat i que el desenvolupador rebi feedback real abans de publicar al public general.

---

## 4. Data Safety (Declaracio de Privadesa de Dades)

**Que es?**
Una seccio obligatoria a Google Play Console on declares quines dades recull, comparteix i tracta la teva app.

**Has de declarar:**
- Si l'app recull dades (localitzacio, contactes, fitxers, etc.)
- Si les dades es comparteixen amb tercers
- Si les dades s'encripten en transit
- Si l'usuari pot sol-licitar l'eliminacio de les seves dades

**Per a la nostra Calculadora:**
- No recollim cap dada personal
- No hi ha connexio a internet
- No es comparteixen dades amb tercers
- Declaracio: "Aquesta app no recull ni comparteix dades d'usuari"

---

## 5. versionCode i versionName

### versionCode (enter)
- **Que es:** Un numero enter intern que identifica cada versio de l'app.
- **Us:** Nomes el sistema Android i Google Play el fan servir. L'usuari no el veu.
- **Regla:** Ha de ser **estrictament creixent** a cada actualitzacio. Si la versio actual es `1`, la seguent ha de ser `2` o superior.
- **Exemple:** `versionCode = 1`

### versionName (cadena de text)
- **Que es:** Una cadena de text visible per a l'usuari que indica la versio de l'app.
- **Us:** Es purament informatiu. L'usuari el veu a la fitxa de Google Play i a la configuracio del dispositiu.
- **Format habitual:** Semantic Versioning -> `MAJOR.MINOR.PATCH` (ex: `1.0.0`)
- **Exemple:** `versionName = "1.0"`

### Diferencia clau:
| Caracteristica  | versionCode         | versionName         |
|-----------------|---------------------|---------------------|
| Tipus           | Enter (Int)         | String              |
| Visible usuari  | No                  | Si                  |
| Unic i creixent | Obligatoriament si  | No obligatori       |
| Proposit        | Control d'actualitzacions | Informacio a l'usuari |

---

## 6. Signatura Digital (Keystore)

### Que es un Keystore?
Un fitxer (.jks o .keystore) que conte les claus criptografiques per signar digitalment l'app. La signatura garanteix:
- **Autenticitat:** L'app prové del desenvolupador legítim.
- **Integritat:** L'app no ha estat modificada des de la seva publicacio.

### Tipus de claus amb Play App Signing:
- **Upload Key (clau de pujada):** La que tu controles. Signes l'AAB amb ella.
- **App Signing Key (clau de signatura):** La gestiona Google. Es la que es fa servir per signar l'APK final.

### Que passa si es perd el Keystore?
- **Amb Play App Signing activat (recomanat):** Pots restablir la clau de pujada (upload key) des de Google Play Console sol-licitant un reset. Google te la clau de signatura final, aixi que l'app continua funcionant.
- **Sense Play App Signing:** **PERDS L'APP COMPLETAMENT.** No podras publicar actualitzacions mai mes. Hauries de crear una app nova amb un paquet diferent i perdries tots els usuaris, ressenyes i estadistiques.

### Recomanacio:
- Activa SEMPRE Play App Signing
- Guarda el Keystore en un lloc segur (gestor de contrasenyes, caixa forta digital)
- Fes copies de seguretat del Keystore i de la contrasenya

---

## 7. Classificacio de Contingut (PEGI) i Privadesa

### Com es determina la classificacio?
Google Play utilitza el questionari de la **IARC (International Age Rating Coalition)** que genera automaticament les classificacions PEGI (Europa), ESRB (America), etc.

### Nivells PEGI:
| Classificacio | Descripcio                                                     |
|---------------|----------------------------------------------------------------|
| **PEGI 3**    | Contingut apte per a totes les edats. Sense violencia, sense llenguatge inadequat, sense contingut sexual. |
| **PEGI 7**    | Pot contenir escenes que podrien espantar nens petits.          |
| **PEGI 12**   | Pot contenir violencia moderada, llenguatge lleu, jocs d'atzar simulats. |
| **PEGI 16**   | Violencia realista, llenguatge fort, referencies a drogues.    |
| **PEGI 18**   | Contingut nomes per a adults: violencia extrema, jocs d'atzar amb diners reals, contingut sexual. |

### Questionari per a la nostra Calculadora:

A continuacio es responen les preguntes tipiques del questionari IARC per a l'app Calculadora:

---

**QUESTIONARI IARC - APP CALCULADORA**

1. **L'app conte violencia?**
   - No

2. **L'app conte contingut sexual o nuesa?**
   - No

3. **L'app permet la compra amb diners reals o jocs d'atzar?**
   - No

4. **L'app conte llenguatge inadequat o vulgar?**
   - No

5. **L'app permet la interaccio entre usuaris (xat, fòrums, compartir contingut)?**
   - No

6. **L'app recull dades personals o de localitzacio?**
   - No

7. **L'app conte publicitat?**
   - No

8. **L'app permet compartir la ubicacio de l'usuari?**
   - No

9. **L'app conte referencies a drogues, alcohol o tabac?**
   - No

10. **L'app conte contingut generat per usuaris?**
    - No

**Resultat esperat: PEGI 3** - Apte per a totes les edats.

---

### Privadesa:
- Cal proporcionar una URL de politica de privadesa (obligatori per a totes les apps)
- Per a apps que no recullen dades, la politica pot ser molt senzilla pero ha d'existir
- Es pot allotjar en una pagina web senzilla o un document public (Google Sites, GitHub Pages, etc.)

---

## Resum del Proces de Publicacio

```
1. Desenvolupar l'app i testejar-la
         |
2. Generar l'AAB signat (Build -> Generate Signed Bundle)
         |
3. Crear compte de Google Play Console (quota unica 25$)
         |
4. Crear fitxa de l'app (titol, descripcio, assets visuals)
         |
5. Completar la seccio Data Safety
         |
6. Respondre el questionari de classificacio de contingut (IARC)
         |
7. Pujar l'AAB a la pista de proves tancades (Closed Testing)
         |
8. Afegir 20 testers i esperar 14 dies
         |
9. Sol-licitar revisio per a produccio
         |
10. Google revisa i aprova (o rebutja) l'app
         |
11. L'app es publica a Google Play!
```