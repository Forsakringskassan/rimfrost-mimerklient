package se.fk.rdl.mimerklient.rest.dto;

import java.time.OffsetDateTime;
import java.util.Objects;

public class DataleveransV2Metadata
{
    private String producent;
    private String publicerare;
    private OffsetDateTime skapad;
    private String breadcrumbId;
    private String korrelationsId;
    private String mimerklientVersion;
    private String mimerDatamodelsVersion;

    public DataleveransV2Metadata producent( String producent )
    {
        this.producent = producent;
        return this;
    }

    public String getProducent()
    {
        return producent;
    }

    public void setProducent( String producent )
    {
        this.producent = producent;
    }

    public DataleveransV2Metadata publicerare( String publicerare )
    {
        this.publicerare = publicerare;
        return this;
    }

    public String getPublicerare()
    {
        return publicerare;
    }

    public void setPublicerare( String publicerare )
    {
        this.publicerare = publicerare;
    }

    public DataleveransV2Metadata skapad( OffsetDateTime skapad )
    {
        this.skapad = skapad;
        return this;
    }

    public OffsetDateTime getSkapad()
    {
        return skapad;
    }

    public void setSkapad( OffsetDateTime skapad )
    {
        this.skapad = skapad;
    }

    public DataleveransV2Metadata breadcrumbId( String breadcrumbId )
    {
        this.breadcrumbId = breadcrumbId;
        return this;
    }

    public String getBreadcrumbId()
    {
        return breadcrumbId;
    }

    public void setBreadcrumbId( String breadcrumbId )
    {
        this.breadcrumbId = breadcrumbId;
    }

    public DataleveransV2Metadata korrelationsId( String korrelationsId )
    {
        this.korrelationsId = korrelationsId;
        return this;
    }

    public String getKorrelationsId()
    {
        return korrelationsId;
    }

    public void setKorrelationsId( String korrelationsId )
    {
        this.korrelationsId = korrelationsId;
    }

    public DataleveransV2Metadata mimerklientVersion( String mimerklientVersion )
    {
        this.mimerklientVersion = mimerklientVersion;
        return this;
    }

    public String getMimerklientVersion()
    {
        return mimerklientVersion;
    }

    public void setMimerklientVersion( String mimerklientVersion )
    {
        this.mimerklientVersion = mimerklientVersion;
    }

    public DataleveransV2Metadata mimerDatamodelsVersion( String mimerDatamodelsVersion )
    {
        this.mimerDatamodelsVersion = mimerDatamodelsVersion;
        return this;
    }

    public String getMimerDatamodelsVersion()
    {
        return mimerDatamodelsVersion;
    }

    public void setMimerDatamodelsVersion( String mimerDatamodelsVersion )
    {
        this.mimerDatamodelsVersion = mimerDatamodelsVersion;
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
        DataleveransV2Metadata dataleveransV2Metadata = (DataleveransV2Metadata) o;
        return Objects.equals( this.producent, dataleveransV2Metadata.producent ) &&
                Objects.equals( this.publicerare, dataleveransV2Metadata.publicerare ) &&
                Objects.equals( this.skapad, dataleveransV2Metadata.skapad ) &&
                Objects.equals( this.breadcrumbId, dataleveransV2Metadata.breadcrumbId ) &&
                Objects.equals( this.korrelationsId, dataleveransV2Metadata.korrelationsId ) &&
                Objects.equals( this.mimerklientVersion, dataleveransV2Metadata.mimerklientVersion ) &&
                Objects.equals( this.mimerDatamodelsVersion, dataleveransV2Metadata.mimerDatamodelsVersion );
    }

    @Override
    public int hashCode()
    {
        return Objects.hash( producent, publicerare, skapad, breadcrumbId, korrelationsId, mimerklientVersion,
                mimerDatamodelsVersion );
    }

    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append( "class DataleveransV2Metadata {\n" );

        sb.append( "    producent: " ).append( toIndentedString( producent ) ).append( "\n" );
        sb.append( "    publicerare: " ).append( toIndentedString( publicerare ) ).append( "\n" );
        sb.append( "    skapad: " ).append( toIndentedString( skapad ) ).append( "\n" );
        sb.append( "    breadcrumbId: " ).append( toIndentedString( breadcrumbId ) ).append( "\n" );
        sb.append( "    korrelationsId: " ).append( toIndentedString( korrelationsId ) ).append( "\n" );
        sb.append( "    mimerklientVersion: " ).append( toIndentedString( mimerklientVersion ) ).append( "\n" );
        sb.append( "    mimerDatamodelsVersion: " ).append( toIndentedString( mimerDatamodelsVersion ) ).append( "\n" );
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

