<?xml version="1.0"?>
<xsl:transform version="2.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
		xmlns:xsd="http://www.w3.org/2001/XMLSchema"
                xmlns="http://www.w3.org/1999/xhtml">
  <xsl:output indent="yes"/>

  <xsl:template match="/">
    <html>
      <head>
	<title>Scientifiques</title>
      </head>
      <body>
	<h1>Scientifiques</h1>
	<xsl:apply-templates select="scientifiques/*"/>
      </body>
    </html>
  </xsl:template>
  
</xsl:transform>
