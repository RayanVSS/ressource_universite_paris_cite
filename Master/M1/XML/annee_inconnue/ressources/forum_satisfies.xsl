<?xml version="1.0"?>
<xsl:transform version="2.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="text"/>
	<xsl:template match="/forum">
		<xsl:variable name="long_posts" select="message/body[string-length(normalize-space(text())) >= 15]"/>
		<xsl:variable name="long_posts_have_replies"
			select="every $post in $long_posts satisfies exists($post/replies/message)"/>
		<xsl:text>Tous les posts de longueur plus que 15 ont-ils une réponse? </xsl:text>
		<xsl:value-of select="if ($long_posts_have_replies) then 'Oui' else 'Non'"/>
		<xsl:text>&#10;</xsl:text>

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		<xsl:variable name="authors" select="distinct-values(message/author)"/>
		<xsl:variable name="everyone_answers"
			select="every $user in $authors satisfies some $msg in //message[replies/message]
						satisfies $msg/replies/message/author = $user"/>
		<xsl:text>Est-ce que chaque auteur a répondu à au moins un message? </xsl:text>
		<xsl:value-of select="if ($everyone_answers) then 'Oui' else 'Non'"/>
		<xsl:text>&#10;</xsl:text>

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		<xsl:variable name="has_single_author_replies"
			select="some $post in message satisfies
            (count(distinct-values($post/replies/message/author)) = 1)"/>
		<xsl:text>Existe-t-il un message qui a reçu une ou des réponse(s) d'un unique auteur?</xsl:text>
		<xsl:value-of select="if ($has_single_author_replies) then 'Oui' else 'Non'"/>
		<xsl:text>&#10;</xsl:text>
	</xsl:template>
</xsl:transform>
