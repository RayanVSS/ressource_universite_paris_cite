<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="text" indent="no"/>
	<xsl:key name="idauthor" match="//message" use="author/text()"/>
	<xsl:template match="/">
		<xsl:for-each select="//message[generate-id()=generate-id(key('idauthor', author/text())[1])]">
				<xsl:sort select="author"/>
				<xsl:value-of select="author"/>
				<xsl:text> : </xsl:text>
				<xsl:for-each select="key('idauthor', author/text())">
						<xsl:sort/>
						<xsl:value-of select="@key"/>
						<xsl:text>, </xsl:text>
				</xsl:for-each>
				<xsl:text>&#xa;</xsl:text>
			</xsl:for-each>
	</xsl:template>
</xsl:transform>
