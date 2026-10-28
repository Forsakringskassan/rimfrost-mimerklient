# Changelog

Alla ändringar noteras här under:

## 2.1.0

- Datum: 2026-10-28
- Branch: `feature/model-update-include-FTT-referencedata`

**Ändringar**
- Uppdaterat models-v1 dependency till 1.0.7.

## 2.0.0

- Datum: 2026-10-27
- Branch: `feature/DST-595-uppdatera-mimerklienten`

**Ändringar**
- Ersatt gamla interna flödet med V2. Största ändringen är att vi helt enkelt tar emot och sparar leveransen så länge det är en JSON.

**Nytt**
- Nya DTOer för information ut från klienten.
- Ny endpoint för Underlag, tar emot en JSON som valideras att den är korrekt formaterad och sedan skickas till Mimer för att sparas.

## 1.0.0

- Datum: 2026-09-30
- Branch: `feature/DST-493-ta-bort-codec-fran-mimer-klienten`

**Ändringar**
- Tagit bort **Codec** från klienten

## 0.8.0

- Datum: 2026-09-28
- Branch: `feature/DST-588-klient`

**Ändringar**
- Model/Codec till 0.6.5

## 0.7.2

- Datum: 2026-09-25
- Branch: `feature/fix-models-and-codec-version-for-nsp`


**Ändringar**
- Changelog uppdatering med fixar

## 0.7.1

- Datum: 2026-09-09
- Branch: `feature/step-models-version`


**Ändringar**
- Uppdatering av dependency version för modell, codec och fixtures till `0.6.1`

## 0.7.0

- Datum: 2026-09-08
- Branch: `feature/DST-437-klient-uppdaterad-med-senaste-modeller`


**Ändringar**
- Uppdatering av dependency version för modell, codec och fixtures till `0.6.0`


## 0.6.10

- Datum: 2026-09-25
- Branch: `feature/fix-models-and-codec-version-for-nsp`

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.5.12`


## 0.6.9

- Datum: 2026-09-23
- Branch: `feature/DST-538-fix-model-version-for-nsp`

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.5.11`

## 0.6.8

- Datum: 2026-08-04
- Branch: `feature/DST-341-formansarendeid-nullable`

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.5.4`

## 0.6.7

- Datum: 2026-07-06
- Branch: `feature/DST-324-klient-till-0.5.2`

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.5.2`

## 0.6.6

- Datum: 2026-06-30
- Branch: `feature/DST-312-klient-till-0.4.10`

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.4.10`

## 0.6.5

Datum: 2026-06-29

**Ändringar**
- Uppdatering av dependency version för modell och codec till `0.4.9`

## 0.6.4

Datum 2026-06-25

Versionbump för att Nexus kapade 0.6.3

## 0.6.3

Datum: 2026-06-18

**Ändringar**
- Uppdatering av dependency version för modell och codec till 0.4.7

## 0.6.2

Datum: 2026-06-18

**Ändringar**
- Uppdatering av dependency version för modell och codec till 0.4.4

## 0.6.1

- Datum 2026-06-16
- Branch: `feature/DST-154
- 
  **Ändringar**:
- La in javadocs i build.gradle så att det följer med klienten när man importerar den

## 0.6.0

- Datum: 2026-06-15
- Branch: `feature/DST-204-uppdatera-klienten-att-anvanda-sig-av-datamodell-0.4.3`

**Ändringar**:
- Tagit bort BidragssparrsMapper, YrkandeEnricher och ReferensData klasserna
  - _Behövs inte längre då relationerna mappas direkt i deras enums i mimer-datamodels_

## 0.5.0

- Datum: 2026-02-28
- Branch: `feature/KOAN-10061-uppdatera-mimer-klient-med-senaste-referensdata-fran-datamodels`
- Beslut enligt: [ADR-RDL-012](https://confluence.sfa.se/spaces/RD/pages/2661222702/ADR-RDL-012+Anv%C3%A4nd+BSPTyper+f%C3%B6r+bidragssp%C3%A4rr)


- Ändringar:
  - Implementerat _BidragssparrMapper_ som mappar `Bsptyper` till noll eller flera `Sakfragetyper`
  - Implementerat _YrkandeEnricher_ som kollar om **Yrkandet** innehåller en eller flera **Bidragsspärrar** och i så fall berikar _Bidragssparrsobjekten_ enligt mappern

**OBS**: Det statiska datat i [Referensdata.java](implementation/src/main/java/se/fk/rdl/mimerklient/model/Referensdata.java) bygger förtillfället upp hård-kodade produkter/ingånar med namn,kod och beskrivning _"okänd"_. Detta är en temporär lösning tills att det faktiskt finns fördefinerade produkter,ingånar och organisationer som kan refereras till.

## 0.4.6

- Datum: 2026-05-22

Ändringar
 - Uppdaterat Datamodels och Codec dependency till version 0.2.10
