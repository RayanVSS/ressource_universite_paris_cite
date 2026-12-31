<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text" indent="no"/>
  <xsl:template match="/">
		<xsl:text>Time, </xsl:text>
		<xsl:apply-templates select="//author[not(.=preceding::*)]">
			<xsl:sort/>
		</xsl:apply-templates>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
	<xsl:template match="*">
		<xsl:value-of select="."/>
		<xsl:text>, </xsl:text>
	</xsl:template>
</xsl:transform>
