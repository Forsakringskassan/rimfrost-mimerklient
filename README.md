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

## Krav

Klienten behöver:
- Ta emot och paketera **Yrkande** objekt i ett **Dataleverans**-meddelande enligt senaste **Codec** version.
- Skicka det paketerade **Yrkande** objektet till korrekt endpoint i **Mimer**.
- Ta emot och paketera **Handlaggning** objekt i ett **Dataleverans**-meddelande enligt senaste **Codec** version.
- Skicka det paketerade **Handlaggning** objektet till korrekt endpoint i **Mimer**.
- Hämta processtillstånd från **Mimer** genom:
  - KorrelationsId
  - UUID (leveransId)

### Modeller och Codec

**Modeller**:

```gradle
GroupId: se.fk.mimer.models
ArtifactId: models-v1
```

**Codec**:

```gradle
GroupId: se.fk.mimer.codecs
ArtifactId: codec-v1
```

**Codec** och **modellerna** ska alltid använda sig av samma version.

Läs mer om **Codec** och **modeller** i dess [README.md](https://scm.sfa.se/projects/RDL/repos/mimer-datamodels/browse/README.md)

## Distribution & tillgänglighet

Biblioteket distribueras via Försäkringskassans [Nexus-repository](https://java.repo.sfa.se/#browse/browse:java-all:se%2Ffk%2Fmimer%2Fmimer-klient).

## Installation

GroupId: se.fk.mimer   
ArtifactId: mimer-klient  
Version: 0.3.0  

För att använda klientbiblioteket behöver den importeras som en dependency i `build.gradle`.  

Exempel för Gradle: 

```java
dependencies {
    implementation 'se.fk.mimer:mimer-klient:0.3.0'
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

        //Spara yrkande
        ProducentMetada metadata = new ProducentMetada();
        Yrkande yrkande = new Yrkande();                    //Kan även vara en subtyp av 'Yrkande'

        UUID id = client.sparaYrkande( yrkande, metadata );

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

### ServiceLoader / Service Provider (SPI)

Mimer klienten använder Java **ServiceLoader (SPI)** för att koppla ihop API och implementation utan compile-time-beroenden.

#### Arkitekturöversikt - Moduler
 
- `api` innehåller:
  - `MimerClient` (interface)
  - `MimerClientFactory`
  - `MimerClientProvider` (SPI-interface)
- `implementation` innehåller:
  - Faktisk implementation av `MimerClient`
  - Implementation av `MimerClientProvider`
  - Filen:

```shell
META-INF/services/se.fk.mimer.spi.MimerClientProvider
```

- `client` (aggregator) exponerar:
  - `api` på compile classpath
  - `implementation` endast på runtime

`MimerClientFactory` använder:
```shell
ServiceLoader<MimerClientProvider>
```
för att hitta implementation vid runtime.

#### Hur det fungerar

1. Konsumenten anropar:
```java
MimerClient client = MimerClientFactory.create(config);
```
2. `MimerClientFactory` laddar alla tillgängliga `MimerClientProvider` via **ServiceLoader**.
3. Implementationens provider hittas via:
```shell
META-INF/services/se.fk.mimer.spi.MimerClientProvider
```
4. Providern skapar den interna implementationen.

Detta gör att:

- **API** inte har compile-beroende på implementation
- **Implementation** är helt dold från konsumenten

Målet med SPI-lösningen är att:

- Möjliggöra intern refaktorering utan breaking changes
- Hålla implementation helt dold
- Exponera en enda dependency för konsumenter
- Undvika direkt beroende mellan API och implementation

## Support & kontakt

- Produktansvarigt team: Team Jawas

---

- Senast uppdaterad: 2026-03-18