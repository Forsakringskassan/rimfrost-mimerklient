package se.fk.rdl.mimerproxy.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import jakarta.enterprise.context.ApplicationScoped;
import se.fk.rdl.mimerproxy.exceptions.MimerProxyException;
import se.fk.rdl.mimerproxy.models.DataObject;
import se.fk.rdl.mimerproxy.models.Dataleverans;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

@ApplicationScoped
public class DataTransformer
{
    ObjectMapper objectMapper;

    public DataTransformer( ObjectMapper objectMapper )
    {
        this.objectMapper = objectMapper;
        this.objectMapper.registerModule( new Jdk8Module() );
    }

    public String serialisera( List<DataObject> dataObjectList )
    {
        Dataleverans dataleverans = new Dataleverans( readFile("context.json"), dataObjectList );
        return parseDataleveransToString( dataleverans );
    }

    public List<DataObject> deserialisera( String dataleverans )
    {
        Dataleverans dl = parseDataleveransFromString( dataleverans );
        return dl.getDataObjects();
    }

    private Dataleverans parseDataleveransFromString( String dataleverans )
    {
        try
        {
            return objectMapper.readValue( dataleverans, Dataleverans.class );
        }
        catch( IOException e )
        {
            throw new MimerProxyException( "Error parsing dataleverans from string", e );
        }
    }

    public String parseDataleveransToString( Dataleverans dataDelivery )
    {
        ObjectWriter ow = objectMapper.writer().withDefaultPrettyPrinter();
        try
        {
            return ow.writeValueAsString( dataDelivery );
        }
        catch( JsonProcessingException e )
        {
            throw new MimerProxyException( "Failed to parse dataleverans to string", e );
        }
    }

    private String readFile(String file)
    {
        ClassLoader classLoader = getClass().getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(file);
        return readFromInputStream(inputStream);
    }

    private String readFromInputStream( InputStream inputStream)
    {
        try
        {
            StringBuilder resultStringBuilder = new StringBuilder();
            try ( BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                while ((line = br.readLine()) != null) {
                    resultStringBuilder.append(line).append("\n");
                }
            }
            return resultStringBuilder.toString();
        }
        catch( IOException e )
        {
            throw new RuntimeException( e );
        }
    }

    private String createContext()
    {
        return """
                {
                    "@vocab" : "http://data.sfa.se/",
                    "Beslut" : {
                      "@id" : "http://data.sfa.se/Beslut"
                    },
                    "ProduceratResultat" : {
                      "@id" : "http://data.sfa.se/ProduceratResultat"
                    },
                    "RollIKundbehov" : {
                      "@id" : "http://data.sfa.se/RollIKundbehov"
                    },
                    "type" : "@type",
                    "StatligtStod" : {
                      "@id" : "http://data.sfa.se/StatligtStod"
                    },
                    "Utforare" : {
                      "@id" : "http://data.sfa.se/Utforare"
                    },
                    "Period" : {
                      "@id" : "http://data.sfa.se/Period"
                    },
                    "Person" : {
                      "@id" : "http://data.sfa.se/Person"
                    },
                    "Kundbehovsflode" : {
                      "@id" : "http://data.sfa.se/Kundbehovsflode"
                    },
                    "Erbjudande" : {
                      "@id" : "http://data.sfa.se/Erbjudande"
                    },
                    "Kontouppgift" : {
                      "@id" : "http://data.sfa.se/Kontouppgift"
                    },
                    "Produkt" : {
                      "@id" : "http://data.sfa.se/Produkt"
                    },
                    "Kundbehov" : {
                      "@id" : "http://data.sfa.se/Kundbehov"
                    },
                    "RollerIKundbehov" : {
                      "@id" : "http://data.sfa.se/RollerIKundbehov"
                    },
                    "Ersattning" : {
                      "@id" : "http://data.sfa.se/Ersattning"
                    }
                  }
                """;
    }

}
