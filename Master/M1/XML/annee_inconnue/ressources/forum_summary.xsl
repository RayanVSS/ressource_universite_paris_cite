<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
		xmlns:xs="http://www.w3.org/2001/XMLSchema"
		xmlns:tns="http://blurp.org/tns">
	<xsl:output method="xml" indent="yes"/>
	<xsl:include href="forum_date_func_imp.xsl"/>
	<xsl:template match="/forum">
		<summary>
			<!-- Nombre total de messages -->
			<total_messages><xsl:value-of select="count(//message)"/></total_messages>
			<!-- Résumé de chaque post initial -->
			<xsl:for-each select="message">
				<post_summary>
					<id><xsl:value-of select="@key"/></id>
					<author><xsl:value-of select="author"/></author>
          <replies_count><xsl:value-of select="count(replies/message)"/></replies_count>
          <!-- Liste des auteurs qui ont répondu -->
          <replying_authors>
						<xsl:for-each select="distinct-values(replies/message/author)">
							<author><xsl:value-of select="."/></author>
						</xsl:for-each>
					</replying_authors>
					<!-- Temps moyen de réponse (si timestamps sont disponibles) -->
					<xsl:if test="replies/message/date">
						<average_response_time>
							<xsl:variable name="initial_time" select="date"/>
							<xsl:variable name="response_times" select="
                                for $reply in replies/message/date
                                return tns:convert($reply,$reply/@format) - tns:convert($initial_time,$initial_time/@format)
																"/>
							<xsl:value-of select="avg($response_times)"/>
						</average_response_time>
					</xsl:if>
				</post_summary>
			</xsl:for-each>
		</summary>
	</xsl:template>
</xsl:transform>
