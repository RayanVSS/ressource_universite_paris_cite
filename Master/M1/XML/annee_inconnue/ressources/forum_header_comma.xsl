<?xml version="1.0"?>
<xsl:stylesheet version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text" indent="no"/>
  <xsl:template match="/">
		<xsl:text>Time, </xsl:text>
		<xsl:apply-templates select="//author[not(.=preceding::*)]"/>
		<xsl:text>&#xa;</xsl:text>
  </xsl:template>
	<xsl:template match="author">
		<xsl:value-of select="."/>
		<xsl:call-template name="comma"/>
	</xsl:template>
	<xsl:template name="comma">
			<!-- virgule si ce n'est pas le dernier -->
			<xsl:if test="position() != last()">
				<xsl:text>, </xsl:text>
			</xsl:if>
	</xsl:template>
</xsl:stylesheet>
