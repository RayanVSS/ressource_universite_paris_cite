<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" >
	<xsl:template match="message[author='Fry']" priority="2">
		Template message de Fry : <xsl:value-of select="name(.)"/>
		<xsl:apply-templates/>
	</xsl:template>
	<xsl:template match="message[subject]">
		Template message avec sujet : <xsl:value-of select="name(.)"/>
		<xsl:apply-templates/>
	</xsl:template>
</xsl:transform>
