<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text" indent="no"/>
  <xsl:variable name="toto" select="//author[not(.=preceding::*)]" as="node()*"/>
	<xsl:template match="/">
		<xsl:text>Time, </xsl:text>
		<xsl:value-of select="$toto" separator=", "/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
