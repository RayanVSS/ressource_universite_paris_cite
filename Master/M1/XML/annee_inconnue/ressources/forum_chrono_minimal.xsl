<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text"/>
	<!-- seul le noeud racine sera actif pendant l'exécution -->
	<xsl:template match="/">
		<xsl:value-of select="//date" separator="&#xa;"/>
		<xsl:text>&#xa;</xsl:text>
	</xsl:template>
</xsl:transform>
