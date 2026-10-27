package se.fk.rdl.mimerklient.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.time.OffsetDateTime;
import java.util.Objects;

@JsonTypeName( "GetDataleveransV2Response" )
public class GetDataleveransV2Response
{
    private String leveransId;
    private OffsetDateTime mottagen;
    private Integer storlek;
    private String korrelationsId;
    private String data;

    public GetDataleveransV2Response leveransId( String leveransId )
    {
        this.leveransId = leveransId;
        return this;
    }

    public boolean isValid()
    {
        return leveransId != null && mottagen != null && storlek != null && korrelationsId != null && data != null;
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

    public GetDataleveransV2Response mottagen( OffsetDateTime mottagen )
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

    public GetDataleveransV2Response storlek( Integer storlek )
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

    public GetDataleveransV2Response korrelationsId( String korrelationsId )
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

    public GetDataleveransV2Response data( String data )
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
        GetDataleveransV2Response getDataleveransV2Response = (GetDataleveransV2Response) o;
        return Objects.equals( this.leveransId, getDataleveransV2Response.leveransId ) &&
                Objects.equals( this.mottagen, getDataleveransV2Response.mottagen ) &&
                Objects.equals( this.storlek, getDataleveransV2Response.storlek ) &&
                Objects.equals( this.korrelationsId, getDataleveransV2Response.korrelationsId ) &&
                Objects.equals( this.data, getDataleveransV2Response.data );
    }

    @Override
    public int hashCode()
    {
        return Objects.hash( leveransId, mottagen, storlek, korrelationsId, data );
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append( "class GetDataleveransV2Response {\n" );

        sb.append( "    leveransId: " ).append( toIndentedString( leveransId ) ).append( "\n" );
        sb.append( "    mottagen: " ).append( toIndentedString( mottagen ) ).append( "\n" );
        sb.append( "    storlek: " ).append( toIndentedString( storlek ) ).append( "\n" );
        sb.append( "    korrelationsId: " ).append( toIndentedString( korrelationsId ) ).append( "\n" );
        sb.append( "    data: " ).append( toIndentedString( data ) ).append( "\n" );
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

