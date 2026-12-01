package se.fk.rdl.mimerklient.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeName;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@JsonTypeName( "ListaDataleveranserV2Response" )
public class ListaDataleveranserV2Response
{
    private List<DataleveransV2Details> leveranser;

    public ListaDataleveranserV2Response leveranser( List<DataleveransV2Details> leveranser )
    {
        this.leveranser = leveranser;
        return this;
    }

    @JsonProperty( "leveranser" )
    public List<DataleveransV2Details> getLeveranser()
    {
        return leveranser;
    }

    @JsonProperty( "leveranser" )
    public void setLeveranser( List<DataleveransV2Details> leveranser )
    {
        this.leveranser = leveranser;
    }

    public ListaDataleveranserV2Response addLeveranserItem( DataleveransV2Details leveranserItem )
    {
        if( this.leveranser == null )
        {
            this.leveranser = new ArrayList<>();
        }

        this.leveranser.add( leveranserItem );
        return this;
    }

    public ListaDataleveranserV2Response removeLeveranserItem( DataleveransV2Details leveranserItem )
    {
        if( leveranserItem != null && this.leveranser != null )
        {
            this.leveranser.remove( leveranserItem );
        }

        return this;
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
        ListaDataleveranserV2Response listaDataleveranserV2Response = (ListaDataleveranserV2Response) o;
        return Objects.equals( this.leveranser, listaDataleveranserV2Response.leveranser );
    }

    @Override
    public int hashCode()
    {
        return Objects.hash( leveranser );
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append( "class ListaDataleveranserV2Response {\n" );

        sb.append( "    leveranser: " ).append( toIndentedString( leveranser ) ).append( "\n" );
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

