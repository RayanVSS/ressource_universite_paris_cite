<?xml version="1.0"?>
<xsl:transform version="2.0"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
	xmlns:xsd="http://www.w3.org/2001/XMLSchema"
	xmlns:tns="http://blurp.org/tns">
  <xsl:output method="text" indent="no"/>
	<xsl:include href="forum_date_func_imp.xsl"/>
  <xsl:template match="/">
		<xsl:apply-templates select="//message">
			<xsl:sort select="author"/>
			<xsl:sort select="tns:convert(date,date/@format)"/>
		</xsl:apply-templates>
	</xsl:template>
	<xsl:template match="*">
		<xsl:value-of select="date"/>
		<xsl:text> : </xsl:text>
		<xsl:value-of select="author"/>
		<xsl:text>&#xA;</xsl:text>
	</xsl:template>
</xsl:transform>
