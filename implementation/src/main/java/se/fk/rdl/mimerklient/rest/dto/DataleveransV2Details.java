package se.fk.rdl.mimerklient.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.time.OffsetDateTime;
import java.util.Objects;


@JsonTypeName( "DataleveransV2Details" )
public class DataleveransV2Details
{
    private String leveransId;
    private OffsetDateTime mottagen;
    private Integer storlek;
    private String korrelationsId;
    private String objektnyckel;
    private String url;

    public DataleveransV2Details leveransId( String leveransId )
    {
        this.leveransId = leveransId;
        return this;
    }

    @JsonProperty( "leveransId" )
    public String getLeveransId()
    {
        return leveransId;
    }

    @JsonProperty( "leveransId" )
    public void setLeveransId( String leveransId )
    {
        this.leveransId = leveransId;
    }

    public DataleveransV2Details mottagen( OffsetDateTime mottagen )
    {
        this.mottagen = mottagen;
        return this;
    }

    @JsonProperty( "mottagen" )
    public OffsetDateTime getMottagen()
    {
        return mottagen;
    }

    @JsonProperty( "mottagen" )
    public void setMottagen( OffsetDateTime mottagen )
    {
        this.mottagen = mottagen;
    }

    public DataleveransV2Details storlek( Integer storlek )
    {
        this.storlek = storlek;
        return this;
    }

    @JsonProperty( "storlek" )
    public Integer getStorlek()
    {
        return storlek;
    }

    @JsonProperty( "storlek" )
    public void setStorlek( Integer storlek )
    {
        this.storlek = storlek;
    }

    public DataleveransV2Details korrelationsId( String korrelationsId )
    {
        this.korrelationsId = korrelationsId;
        return this;
    }


    @JsonProperty( "korrelationsId" )
    public String getKorrelationsId()
    {
        return korrelationsId;
    }

    @JsonProperty( "korrelationsId" )
    public void setKorrelationsId( String korrelationsId )
    {
        this.korrelationsId = korrelationsId;
    }

    public DataleveransV2Details objektnyckel( String objektnyckel )
    {
        this.objektnyckel = objektnyckel;
        return this;
    }

    @JsonProperty( "objektnyckel" )
    public String getObjektnyckel()
    {
        return objektnyckel;
    }

    @JsonProperty( "objektnyckel" )
    public void setObjektnyckel( String objektnyckel )
    {
        this.objektnyckel = objektnyckel;
    }

    public DataleveransV2Details url( String url )
    {
        this.url = url;
        return this;
    }

    @JsonProperty( "url" )
    public String getUrl()
    {
        return url;
    }

    @JsonProperty( "url" )
    public void setUrl( String url )
    {
        this.url = url;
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
        DataleveransV2Details dataleveransV2Details = (DataleveransV2Details) o;
        return Objects.equals( this.leveransId, dataleveransV2Details.leveransId ) &&
                Objects.equals( this.mottagen, dataleveransV2Details.mottagen ) &&
                Objects.equals( this.storlek, dataleveransV2Details.storlek ) &&
                Objects.equals( this.korrelationsId, dataleveransV2Details.korrelationsId ) &&
                Objects.equals( this.objektnyckel, dataleveransV2Details.objektnyckel ) &&
                Objects.equals( this.url, dataleveransV2Details.url );
    }

    @Override
    public int hashCode()
    {
        return Objects.hash( leveransId, mottagen, storlek, korrelationsId, objektnyckel, url );
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append( "class DataleveransV2Details {\n" );

        sb.append( "    leveransId: " ).append( toIndentedString( leveransId ) ).append( "\n" );
        sb.append( "    mottagen: " ).append( toIndentedString( mottagen ) ).append( "\n" );
        sb.append( "    storlek: " ).append( toIndentedString( storlek ) ).append( "\n" );
        sb.append( "    korrelationsId: " ).append( toIndentedString( korrelationsId ) ).append( "\n" );
        sb.append( "    objektnyckel: " ).append( toIndentedString( objektnyckel ) ).append( "\n" );
        sb.append( "    url: " ).append( toIndentedString( url ) ).append( "\n" );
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

