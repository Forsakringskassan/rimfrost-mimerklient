package se.fk.rdl.mimerklient.internal.facade;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import se.fk.mimer.producermodels.DataObject;
import se.fk.mimer.producermodels.Ersattning;
import se.fk.mimer.producermodels.Kontouppgift;
import se.fk.mimer.producermodels.Period;
import se.fk.mimer.producermodels.ProduceratResultat;
import se.fk.mimer.producermodels.Utforare;
import se.fk.mimer.producermodels.bidragssparr.AnledningIngenBidragssparr;
import se.fk.mimer.producermodels.bidragssparr.BedomdMedvetenhet;
import se.fk.mimer.producermodels.bidragssparr.Bidragssparr;
import se.fk.mimer.producermodels.bidragssparr.BidragssparrStatus;
import se.fk.mimer.producermodels.bidragssparr.GrundForBeslut;
import se.fk.mimer.producermodels.bidragssparr.GrundForUtredning;
import se.fk.rdl.mimerklient.api.MimerClient;
import se.fk.rdl.mimerklient.api.exceptions.MimerKlientException;
import se.fk.rdl.mimerklient.api.model.LeveransMetadata;
import se.fk.rdl.mimerklient.api.model.QueryParams;
import se.fk.rdl.mimerklient.internal.factory.DataTransformerFactory;
import se.fk.rdl.mimerklient.internal.factory.ObjectMapperFactory;
import se.fk.rdl.mimerklient.internal.utils.DataTransformer;
import se.fk.rdl.slussen.api.DataleveransApi;
import se.fk.rdl.slussen.model.DataleveransSvar;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class MimerFacade implements MimerClient
{
    DataleveransApi leveransClient;

    private final DataTransformer dataTransformer = DataTransformerFactory.defaultTransformer();

    @Inject
    public MimerFacade( @RestClient DataleveransApi leveransClient )
    {
        this.leveransClient = leveransClient;
    }


    @Override
    public UUID sparaLeverans( LeveransMetadata meta, List<DataObject> data )
    {
        String leverans = dataTransformer.serialisera( data );
        Response response;
        try
        {
            response = leveransClient.processDataleveransV1( leverans,
                    meta.getProducent(),
                    meta.getPublicerare(),
                    meta.getBeskrivning(),
                    meta.getLeveransDatum().toString(),
                    meta.getBreadcrumbId().toString(),
                    meta.getGallringsDatum() != null ? meta.getGallringsDatum().toString() : null,
                    meta.getKorrelationsId() != null ? meta.getKorrelationsId() : null
            );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "Failed to save data delivery in Mimer: ", e );
        }

        DataleveransSvar svar;
        try
        {
            svar = response.readEntity( DataleveransSvar.class );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "Failed to parse response from Mimer", e );
        }
        return svar.getUuid();
    }


    @Override
    public List<DataObject> hamtaLeveransByKorrelationsId( String konsument, String korrelationsId )
    {
        Response response;
        try
        {
            response = leveransClient.getDataleveransByKorrelationIdV1( konsument, korrelationsId );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "Failed to fetch delivery from Mimer: ", e );
        }
        String entity = response.readEntity( String.class );
        if( entity.isEmpty() )
        {
            return new ArrayList<>();
        }
        return dataTransformer.deserialisera( entity );
    }


    @Override
    public List<DataObject> hamtaLeveransByUuid( String konsument, UUID uuid )
    {
        Response response;
        try
        {
            response = leveransClient.getDataDeliveryFromS3V1( konsument, uuid.toString() );
        }
        catch( Exception e )
        {
            throw new MimerKlientException( "Failed to fetch delivery from Mimer: ", e );
        }
        String entity = response.readEntity( String.class );
        if( entity.isEmpty() )
        {
            return new ArrayList<>();
        }
        return dataTransformer.deserialisera( entity ) != null ? dataTransformer.deserialisera( entity ) :
                new ArrayList<>();
    }

    @Override
    public String hamtaProduceratResultat( String konsument, QueryParams query )
    {
        //TODO: Implementera ett faktiskt API anrop som hämtar och retunerar data från grafen

        //Dummy code to be removed
        if( konsument.isEmpty() )
        {
            throw new MimerKlientException( "Failed to fetch data from Mimer", new Exception( "Producenten är inte " +
                    "godkänd." ) );
        }


        Ersattning ersattning = new Ersattning(
                UUID.randomUUID(),
                UUID.randomUUID(),
                1,
                "avserPerson",
                new Period( ZonedDateTime.now().minusDays( 30 ), ZonedDateTime.now() ),
                "typ",
                "beloppstyp",
                new BigDecimal( 10000 ),
                0.5,
                "periodisering",
                "andringsorsak",
                "avslagsanledning",
                "status",
                "berakningsgrund"
        );

        List<Kontouppgift> utforarkonto = new ArrayList<>();
        utforarkonto.add( new Kontouppgift( "BG", "1234567891", false ) );

        List<Kontouppgift> betaltjanstkonto = new ArrayList<>();
        betaltjanstkonto.add( new Kontouppgift( "BG", "9876543219", true ) );

        Utforare utforare = new Utforare(
                UUID.randomUUID(),
                UUID.randomUUID(),
                1,
                "avserPerson",
                new Period( ZonedDateTime.now().minusDays( 10 ), ZonedDateTime.now().minusDays( 5 ) ),
                "typ",
                "status",
                utforarkonto,
                betaltjanstkonto
        );

        Bidragssparr bidragssparr = new Bidragssparr(
                UUID.randomUUID(),
                UUID.randomUUID(),
                1,
                "avserPerson",
                new Period( ZonedDateTime.now().minusDays( 5 ), ZonedDateTime.now().minusDays( 2 ) ),
                "typ",
                "status",
                AnledningIngenBidragssparr.OSKALIGT_PGA_BARNETS_BASTA,
                BedomdMedvetenhet.AGERAT_MEDVETET_ELLER_GROVT_VARDSLOST,
                true,
                BidragssparrStatus.BORTTAGEN,
                GrundForBeslut.ORIKTIGA_UPPGIFTER,
                GrundForUtredning.BROTTSMISSTANKE
        );

        List<ProduceratResultat> produceradeResultat = new ArrayList<>();
        produceradeResultat.add( ersattning );
        produceradeResultat.add( utforare );
        produceradeResultat.add( bidragssparr );

        ObjectMapper mapper = ObjectMapperFactory.defaultMapper();

        String jsonString;
        try
        {
            jsonString = mapper.writeValueAsString( produceradeResultat );
        }
        catch( JsonProcessingException e )
        {
            throw new RuntimeException( e );
        }

        return jsonString;
    }
}
