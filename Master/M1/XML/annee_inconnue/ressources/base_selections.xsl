<?xml version="1.0"?>
<xsl:transform
    version="2.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text" indent="no"/>

  <xsl:template match="/">
    <!-- tous les fils de <elements> : 1, 16 -->
    <xsl:text>0 : </xsl:text>
    <xsl:apply-templates select="elements/*"/>
    <xsl:text>&#xa;</xsl:text>
    <!-- à compléter sur le même modèle -->
  </xsl:template>

  <xsl:template match="*">
    <xsl:value-of select="@id"/>
    <text>, </text>
  </xsl:template>
  
</xsl:transform>
