<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" >
	<xsl:template match="*">
		Template générique : <xsl:value-of select="name(.)"/>
		<xsl:apply-templates/>
	</xsl:template>
	<xsl:template match="*/*/*">
		Template prof 3 : <xsl:value-of select="name(.)"/>
	</xsl:template>
</xsl:transform>
