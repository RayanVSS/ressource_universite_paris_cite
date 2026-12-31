<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text"/>
	<xsl:template match="//forum/message">
		<xsl:value-of select="author"/>
		<xsl:text> a écrit &#xab; </xsl:text>
		<xsl:value-of select="body"/>
		<xsl:text> &#xbb;&#xa;</xsl:text>
		<xsl:apply-templates select="replies"/>
	</xsl:template>
	<xsl:template match="replies/message">
		<xsl:value-of select="author"/>
		<xsl:text> a répondu &#xab; </xsl:text>
		<xsl:value-of select="body"/>
		<xsl:text> &#xbb;&#xa;</xsl:text>
		<xsl:apply-templates select="replies"/>
	</xsl:template>
</xsl:transform>
