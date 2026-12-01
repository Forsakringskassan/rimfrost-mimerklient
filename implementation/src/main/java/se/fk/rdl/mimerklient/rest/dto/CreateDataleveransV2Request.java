package se.fk.rdl.mimerklient.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.util.Objects;

@JsonTypeName( "CreateDataleveransV2Request" )
public class CreateDataleveransV2Request
{
    private DataleveransV2Metadata metadata;
    private String data;
    private String s3Prefix;

    public CreateDataleveransV2Request metadata( DataleveransV2Metadata metadata )
    {
        this.metadata = metadata;
        return this;
    }


    @JsonProperty( "metadata" )
    public DataleveransV2Metadata getMetadata()
    {
        return metadata;
    }

    @JsonProperty( "metadata" )
    public void setMetadata( DataleveransV2Metadata metadata )
    {
        this.metadata = metadata;
    }

    public CreateDataleveransV2Request data( String data )
    {
        this.data = data;
        return this;
    }


    @JsonProperty( "data" )
    public String getData()
    {
        return data;
    }

    @JsonProperty( "data" )
    public void setData( String data )
    {
        this.data = data;
    }

    public CreateDataleveransV2Request s3Prefix( String s3Prefix )
    {
        this.s3Prefix = s3Prefix;
        return this;
    }

    @JsonProperty( "s3Prefix" )
    public String getS3Prefix()
    {
        return s3Prefix;
    }

    @JsonProperty( "s3Prefix" )
    public void setS3Prefix( String s3Prefix )
    {
        this.s3Prefix = s3Prefix;
    }

    @Override
    public boolean equals( Object o )
    {
        if( this == o )
        {
            return true;
        }
        if( o == null || getClass() != o.getClass() )
        {
            return false;
        }
        CreateDataleveransV2Request createDataleveransV2Request = (CreateDataleveransV2Request) o;
        return Objects.equals( this.metadata, createDataleveransV2Request.metadata ) &&
                Objects.equals( this.data, createDataleveransV2Request.data ) &&
                Objects.equals( this.s3Prefix, createDataleveransV2Request.s3Prefix );
    }

    @Override
    public int hashCode()
    {
        return Objects.hash( metadata, data, s3Prefix );
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append( "class CreateDataleveransV2Request {\n" );

        sb.append( "    metadata: " ).append( toIndentedString( metadata ) ).append( "\n" );
        sb.append( "    data: " ).append( toIndentedString( data ) ).append( "\n" );
        sb.append( "    s3Prefix: " ).append( toIndentedString( s3Prefix ) ).append( "\n" );
        sb.append( "}" );
        return sb.toString();
    }

    private String toIndentedString( Object o )
    {
        if( o == null )
        {
            return "null";
        }
        return o.toString().replace( "\n", "\n    " );
    }
}

