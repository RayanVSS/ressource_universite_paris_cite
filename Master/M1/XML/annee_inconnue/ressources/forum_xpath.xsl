<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text"/>
	<xsl:template match="/">
		<xsl:apply-templates select="//comment()"/>
		<xsl:apply-templates select="//processing-instruction()"/>
		<xsl:apply-templates select="//attribute()"/>
	</xsl:template>
	<xsl:template match="attribute()">
		<xsl:text>Attribut: </xsl:text>
		<xsl:value-of select="."/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
	<xsl:template match="comment()">
Commentaire:
		<xsl:value-of select="."/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
	<xsl:template match="processing-instruction()">
		<xsl:text>Instruction: </xsl:text>
		<xsl:value-of select="."/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
