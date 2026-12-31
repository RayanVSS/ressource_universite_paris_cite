<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="xml" indent="yes"/>
	<xsl:template match="/">
		<forum name="futurum">
			<xsl:apply-templates select="*"/>
		</forum>
		</xsl:template>
	<xsl:template match="//message">
		<xsl:element name="message">
			<xsl:attribute name="subject" select="subject"/>
			<xsl:copy-of select="author"/>
			<key><xsl:value-of select="@key"/></key>
			<xsl:copy-of select="date"/>
			<xsl:copy-of select="body"/>
			<xsl:copy select="replies">
				<xsl:apply-templates select="*"/>
			</xsl:copy>
		</xsl:element>
	</xsl:template>
</xsl:transform>
