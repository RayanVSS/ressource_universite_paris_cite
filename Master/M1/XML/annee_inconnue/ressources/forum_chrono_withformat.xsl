<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text"/>
	<!-- le noeud racine est actif
	puis la règle qui lui est appliquée rend actifs tous les noeuds 'date' -->
	<xsl:template match="/">
		<xsl:apply-templates select="//date"/>
	</xsl:template>
	<xsl:template match=".">
		<xsl:value-of select="text()"/>
		<xsl:text> (</xsl:text>
		<xsl:value-of select="@format"/>
		<xsl:text>)&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
