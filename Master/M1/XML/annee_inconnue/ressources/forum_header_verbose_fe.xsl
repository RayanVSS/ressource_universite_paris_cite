<?xml version="1.0"?>
<xsl:stylesheet version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text"/>
  <xsl:template match="/">
		<xsl:variable name="header" select="//author[not(.=preceding::*)]"/>
		<xsl:call-template name="do-header">
			<xsl:with-param name="header" select="$header"/>
		</xsl:call-template>
		<xsl:text>&#xa;</xsl:text>
		<!--..-->
  </xsl:template>
  <xsl:template name="do-header">
		<xsl:param name="header"/>
		<xsl:text>Time, </xsl:text>
		<xsl:for-each select="$header">
			<xsl:value-of select="."/>
			<xsl:if test="position() != last()">
				<xsl:text>, </xsl:text>
			</xsl:if>
    </xsl:for-each>
  </xsl:template>
</xsl:stylesheet> 
