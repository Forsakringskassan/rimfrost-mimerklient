# Changelog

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
