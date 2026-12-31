<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text" indent="no"/>
	<xsl:variable name="headers" select="//author[not(.=preceding::*)]"/>
	<xsl:template match="/">
		<xsl:apply-templates mode="firstrow"/>
		<xsl:apply-templates mode="nextrows"/>
	</xsl:template>
	<!-- first row : header -->
	<xsl:template match="*" mode="firstrow">
		<xsl:text>Rank, Time, </xsl:text>
		<xsl:value-of select="$headers" separator=", "/>
		<xsl:text>, &#xa;</xsl:text>
	</xsl:template>
	<!-- next rows -->
	<xsl:template match="*" mode="nextrows">
		<xsl:for-each select="//message">
			<xsl:variable name="a" select="author"/>
			<xsl:variable name="k" select="@key"/>
			<xsl:number format="  > 1-01 ::" level="multiple" count="message"/>
			<xsl:text>, </xsl:text>
			<xsl:value-of select="date"/>
			<xsl:text>, </xsl:text>
			<xsl:for-each select="$headers">
				<xsl:choose>
					<xsl:when test=". = $a">
						<xsl:value-of select="$k"/>
					</xsl:when>
					<xsl:otherwise>
						<xsl:text>        </xsl:text>
					</xsl:otherwise>
				</xsl:choose>
				<xsl:text>, </xsl:text>
			</xsl:for-each>
			<xsl:text>&#xa;</xsl:text>
		</xsl:for-each>
	</xsl:template>
</xsl:transform>
