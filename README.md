# README - Mimer klient

- Senast uppdaterad: 2026-10-27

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
- Ta emot och paketera **Yrkande** objekt i ett ett **CreateDataleveransV2Request**-meddelande
- Skicka det paketerade **Yrkande** objektet till korrekt endpoint i **Mimer**.
- Ta emot och paketera **Handlaggning** objekt i ett **CreateDataleveransV2Request**-meddelande
- Skicka det paketerade **Handlaggning** objektet till korrekt endpoint i **Mimer**.
- Ta emot och paketera **Underlag** JSON-strängar i ett **CreateDataleveransV2Request**-meddelande
- Skicka det paketerade **Underlag** objektet till korrekt endpoint i **Mimer**
- Hämta leveransmetadata från **Mimer** genom att filtrera med:
  - KorrelationsId (UUID)
  - Från-och-med datum (ZonedDateTime)
  - Till-och-med datum (ZonedDateTime)
  - Prefix (String)
- Hämta ut leveranser från **Mimer** med:
  - LeveransId (UUID)
- Klienten verifierar att inskickade leveransen är korrekt formaterad, därefter skickar vidare för att spara i **Mimer**.
  När leveransen har sparats svarar **Mimer** med ett **DataleveransV2Details** metadata-objekt.

### Modeller

**Modeller**:

```gradle
GroupId: se.fk.mimer.models
ArtifactId: models-v1
```

## Distribution & tillgänglighet

Biblioteket distribueras via Försäkringskassans [Nexus-repository](https://java.repo.sfa.se/#browse/browse:java-all:se%2Ffk%2Fmimer%2Fmimer-klient).

### Kompabilitetsmatris

Matrisen nedan visar vilka versioner av klienten som är kompatibel med vilka versioner av modellerna.
X-axeln representerar Klient version, Y-axeln representerar Modell version.

#### Klient >= 1.0.0

| Modeller / Klient | 1.0.0 | 2.0.0 |
|-------------------|-------|-------|
| 0.6.5             | OK    | OK    |


#### Klient < 1.0.0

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
Version: 2.0.0

För att använda klientbiblioteket behöver den importeras som en dependency i `build.gradle`.

Exempel för Gradle: 

```java
dependencies {
    implementation 'se.fk.mimer.klient:lib:2.0.0'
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
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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

    String korrelationsId = UUID.randomUUID().toString();       // Valfritt: skapa ett korrelationsId och binda sändningen till.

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

    // Svaret är ett LeveransDetaljer-objekt. Innehåller information om leveransen som t.ex. leveransId, korrelationsId och objektnyckel.
    LeveransDetaljer responseDetaljer = client.sparaYrkande( yrkande, metadata );
    System.out.println( responseDetaljer );

    // Nu, hämta vårt Yrkande med leveransId som vi hittar i responset.
    KonsumentMetadata konsumentMetadata = new KonsumentMetadata(
            "DEV",                    //Avsändare
            "1234",                   //Kortnr
            UUID.randomUUID(),        //BreadcrumbId
            "DEV"                     //Konsument
    );

    GetLeveransRespons response = client.hamtaLeverans( konsumentMetadata, responseDetaljer.leveransId() );

    // objektet kommer som en JSON i strängformat i konsollen.
    System.out.println( response.data() );

    // Till sist, lista leveranser. Man kan filtrera med flera olika parameterar som från-och-med datum, till-och-med datum, korrelationsid eller objektnyckel prefix
    // En notering om prefix, det är hur leveranser lagras i er Bucket i S3. Per standard sparas yrkanden under "yrkanden/<leverans-id>", handlaggningar under "handlaggningar/<leverans-id> etc.
    // Dessa parametrar skapas i ett objekt med en builder pattern, eller kan lämnas bort helt om man inte önskar använda sig av query parametrar.

    ListaLeveransRespons exempelListRespons = client.listaLeveranser( konsumentMetadata );

    // ALTERNATIVT EXEMPEL med från-och-med datum samt korrelationsId

    ListaLeveransRespons listResponse = client.listaLeveranser( konsumentMetadata, QueryParametrar.create().from( ZonedDateTime.now().minusDays( 5 ) ).korrelationsId( korrelationsId ) );

    // Svaret är ett ListaLeveransRespons-objekt. Objektet i sig innehåller endast en lista av LeveransDetaljer-objekt.
    System.out.println( listResponse );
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
- Java 21+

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