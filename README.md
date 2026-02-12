# README - Mimer klient

Ett Java-bibliotek som tillhandahåller en typad, versionshanterad REST-klient för Mimers API.

Biblioteket ansvarar för serialisering/deserialisering, endpoint-hantering och felhantering så att konsumenter kan integrera mot **Mimer** utan att behöva arbeta direkt mot OpenAPI-specifikationer eller implementera HTTP-logik själva.

## Syfte & målgrupp

Klienten är framtagen för att förenkla integrationen mellan **Mimer** och externa system. 

Biblioteket:
- Exponerar ett Java-vänligt API
- Kapslar in REST-anrop, endpoints och payloads
- Hanterar serialisering och deserialisering av data
- Tillhandahåller tydlig versionshantering av API-kontrakt

Målgrupp:
- Team som integrerar mot **Mimer** från Java-baserade system
- Konsumenter som vill undvika direkt beroende till OpenAPI-specar

Biblioteket är inte:
- Ett generellt HTTP-klientbibliotek
- Avsett för låg-nivå REST-anrop eller dynamisk endpoint-användning

## Distribution & tillgänglighet

Biblioteket distribueras via Försäkringskassans [Nexus-repository](https://java.repo.sfa.se/#browse/browse:java-all:se%2Ffk%2Fmimer%2Fmimer-klient).

## Installation

GroupId: se.fk.mimer   
ArtifactId: mimer-klient  
Version: 0.1.3  

För att använda klientbiblioteket behöver den importeras som en dependency i `build.gradle.`  

Exempel för Gradle: 

```java
dependencies {
    implementation 'se.fk.mimer:mimer-klient:0.1.3'
}
```

## Snabbstart

Exempel på hur du snabbt kommer igång och gör ett första anrop.

1. Skapa klienten
2. Anropa API:et
3. Hantera resultatet

Exempel: 

```java
    public void MimerClientExample() throws URISyntaxException
    {
        URI baseUri = new URI( "http://mimer-utv.apps.fkdatadev.sfa.se/" );
        MimerClientConfig cfg = new MimerClientConfig( baseUri );

        MimerClient client = MimerClientFactory.create( cfg );

        //Spara leverans
        LeveransMetadata metadata = new LeveransMetadata();
        List<DataObject> leverans = new ArrayList<>();

        UUID id = client.sparaLeverans( metadata, leverans );

        System.out.println(id);
    }
```

## Grundläggande användning

Klienten tillhandahåller en factory-klass som förenklar skapandet av klientinstanser och säkerställer korrekt konfiguration.

Resurserna i klienten:
- Exponerar tydliga namngivna och domänspecifika metoder
- Använder typdate request- och response-objekt
- Kapslar HTTP-metod, path och payload.

## Konfiguration

Tillgängliga konfigurationsalternativ:

- baseUri – obligatorisk
- connectionTimeout – default 5 sekunder
- readTimeout – default 10 sekunder

Alla inställningar görs via buildern (`MimerClientFactory`).

### Header-propagering

Klienten använder MicroProfile Rest Client-mekanismen för header-propagering via konfigurationen:

```shell
org.eclipse.microprofile.rest.client.propagateHeaders
```

Följande HTTP-headers propageras automatiskt från inkommande request till utgående anrop mot Mimers API:

- **KORTNR**
    - Kortnummer från den som skickat anropet
- **AVSANDARE**
  - Motsvarar vem eller vart anropet har skickats ifrån.
- **BREADCRUMB-ID**
  - För att få spårbarhet genom hela anropsflödet.

Detta innebär att applikationen som använder klienten måste:

-  Vara ett REST-baserat API som tar emot inkommande HTTP-requests
-  Exponera ovanstående headers på inkommande anrop
-  Köras i en miljö som stödjer MicroProfile Rest Client

## Versionspolicy

Biblioteket följer Semantic Versioning (SemVer).

- **MAJOR** – breaking changes i publikt API
- **MINOR** – bakåtkompatibel funktionalitet
- **PATCH** – bugfixar

## Utveckling & felsökning

Krav:
- Java 17+

Bygg lokalt:

```shell
./gradlew build
```

Publicera till **Maven Local**

```shell
./gradlew publishToMavenLocal
```

Filerna kan sedan hittas under `C:\Users\<YOUR_USER_ID>\.m2\repository\se\fk\mimer\mimer-klient` och importeras i ett lokalt projekt.

Tester:
- Enhetstester för serialisering och logik
- Integrationstester mot mockad API-server


## Support & kontakt

- Produktansvarigt team: Team Jawas

---

- Senast uppdaterad: 2026-02-10