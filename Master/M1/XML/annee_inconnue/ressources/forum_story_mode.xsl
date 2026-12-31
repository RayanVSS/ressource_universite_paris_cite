<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text" indent="no"/>
	<xsl:template match="/">
		<xsl:text> -- mode firstrow -- &#xa;</xsl:text>
		<xsl:apply-templates mode="firstrow"/>
		<xsl:text> -- mode firstcol -- &#xa;</xsl:text>
		<xsl:apply-templates mode="firstcol"/>
	</xsl:template>
	<!-- first row : header -->
	<xsl:template match="*" mode="firstrow">
		<xsl:text>Time, </xsl:text>
		<xsl:value-of select="//author[not(.=preceding::*)]" separator=", "/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
	<!-- first column -->
	<xsl:template match="*" mode="firstcol">
		<xsl:value-of select="//date" separator=",&#xa;"/>
		<xsl:text>,&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
