# README - Mimer klient

- Senast uppdaterad: 2026-09-28

---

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
- Klienten behöver kunna tolka och hantera datat som tas emot:
  - byte[] representation av datat exakt hur det är lagrat och ser ut i S3.
  - Lista med byte[] som representarar datat exakt hur det är lagrat och ser ut i S3. 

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

### Kompabilitetsmatris

Matrisen nedan visar vilka versioner av klienten som är kompatibel med vilka versioner av modellerna.
X-axeln representerar Klient version, Y-axeln representerar Modell version.

| Modeller / Klient | 0.3.2 | 0.3.3 | 0.3.4 | 0.4.0 | 0.4.1 | 0.4.2 | 0.4.3 | 0.4.4 | 0.4.5 | 0.4.6 | 0.5.0 | 0.6.0 | 0.6.1 | 0.6.2 | 0.6.4 | 0.6.5 | 0.6.6 | 0.6.7 | 0.7.0 | 0.8.0 |
|-------------------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|-------|
| 0.1.3             | OK    | OK    | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.1             | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.2             | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.3             | -     | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.6             | -     | -     | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.8             | -     | -     | -     | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.9             | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.2.10            | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.3.0             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     | -     | -     | -     |
| 0.4.3             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | -     | -     | -     | -     | -     | -     | -     |
| 0.4.4             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | -     | -     | -     | -     | -     | -     |
| 0.4.5             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.4.6             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.4.7             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.4.9             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.4.10            | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.5.2             | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | OK    | OK    | OK    | OK    | -     | -     |
| 0.6.0             |  -    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    | -     |
| 0.6.5             |  -    | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | -     | OK    |


## Installation

GroupId: se.fk.mimer.klient  
ArtifactId: lib  
Version: 0.8.0

För att använda klientbiblioteket behöver den importeras som en dependency i `build.gradle`.

Exempel för Gradle: 

```java
dependencies {
    implementation 'se.fk.mimer.klient:lib:0.8.0'
}
```

Klienten kommer automatiskt att dra in modellerna som ska användas.

## Snabbstart

Exempel på hur du snabbt kommer igång och gör ett första anrop.

1. Skapa klienten
2. Anropa API:et
3. Hantera resultatet

Att notera:

- Mimer verifierar att anropen kommer från en godkänd producent så en platshållare används i exemplet nedan. "DEV" behöver ersättas med en godkänd förmåns delsystemsförkortning för faktiskt användning.
- Fälten: `Konsument` och `Producent` refererar till samma förmånsförkortning. Om data har producerats för `DEV` så kan det enbart konsumeras av `DEV`. 

Exempel: 

```java
import se.fk.mimer.MimerClient;
import se.fk.mimer.MimerClientConfig;
import se.fk.mimer.MimerClientFactory;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.model.KonsumentMetadata;
import se.fk.mimer.model.ProducentMetadata;

import java.net.URI;
import java.util.List;
import java.util.UUID;

public class MimerClientExample
{

  public MimerClientExample()
  {
  }

  public void mimerClientExampleMethod()
  {
    URI baseUri = URI.create( "http://mimer-utv.apps.fkdatadev.sfa.se" );
    MimerClientConfig cfg = new MimerClientConfig( baseUri );

    MimerClient client = MimerClientFactory.create( cfg );

    String korrelationsId = UUID.randomUUID().toString();       // Valfritt: skapa ett korrelationsId och binda
    // sändningen till.

    //Spara yrkande, få tillbaka ett leveransId i konsollen.
    ProducentMetadata metadata = new ProducentMetadata(
            "DEV",                              //Avsändare
            "1234",                             //Kortnr
            UUID.randomUUID(),                  //BreadcrumbId
            "DEV",                              //Producent
            "DEMOSERVICE",                      //Publicerare
            korrelationsId                      //KorrelationsId - Valfritt
    );

    //Kan även vara en subtyp av 'Yrkande'. Vi använder 'Fixtures' för att skapa upp dummy-data
    Yrkande yrkande = YrkandeFixtures.createYrkande();

    UUID id = client.sparaYrkande( yrkande, metadata );
    System.out.println( id );

    // Nu, hämta vårt Yrkande med leveransId.
    KonsumentMetadata konsumentMetadata = new KonsumentMetadata(
            "DEV",                    //Avsändare
            "1234",                   //Kortnr
            UUID.randomUUID(),        //BreadcrumbId
            "DEV"                     //Konsument
    );

    String rawData = client.hamtaLeveransByUuid( id, konsumentMetadata );

    // rawData kommer som en JSON i strängformat i konsollen.
    System.out.println( rawData );

    // Till sist, hämta med korrelationsId
    List<String> rawDataList = client.hamtaLeveransByKorrelationsId( korrelationsId, konsumentMetadata );

    //Listan kommer som en JSON lista av strängar, varje sträng är ett objekt i JSON format.
    System.out.println( rawDataList );
  }
}
```

## Grundläggande användning

Klienten tillhandahåller en factory-klass som förenklar skapandet av klientinstanser och säkerställer korrekt konfiguration.

Resurserna i klienten:
- Exponerar tydliga namngivna och domänspecifika metoder
- Använder typdate request- och response-objekt
- Kapslar HTTP-metod, path och payload.

Läs mer om _Mimer grundläggande användning_ på [confluence](https://confluence.sfa.se/spaces/RD/pages/2539683879/Mimer+-+Grundl%C3%A4ggande+anv%C3%A4ndning).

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