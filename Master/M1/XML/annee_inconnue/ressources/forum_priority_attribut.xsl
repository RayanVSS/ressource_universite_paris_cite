<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" >
	<xsl:template match="message[replies]" priority="1">
		Template réponse : <xsl:value-of select="name(.)"/>
		<xsl:apply-templates/>
	</xsl:template>
	<xsl:template match="message[@key]">
		Template attribut : <xsl:value-of select="name(.)"/>
		<xsl:apply-templates/>
	</xsl:template>
</xsl:transform>
