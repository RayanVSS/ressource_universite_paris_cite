<?xml version="1.0"?>
<xsl:transform version="2.0"
	xmlns:xsd="http://www.w3.org/2001/XMLSchema"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
		<xsl:output method="text" indent="no"/>
		<xsl:param name="afformat" select="false()" as="xsd:boolean"/>
		<xsl:template match="/">
			<xsl:apply-templates select="//date"/>
    </xsl:template>
    <xsl:template match=".">
		<xsl:value-of select="text()"/>
		<xsl:if test="$afformat=true()">
				<xsl:text> (</xsl:text>
				<xsl:value-of select="@format"/>
        <xsl:text>)</xsl:text>
		</xsl:if>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
