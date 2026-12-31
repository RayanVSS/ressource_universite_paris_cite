public class DiscussionEntreRobots
{
	static void discussionEntreRob(TableRonde t)
	{
		t.chadsDiscussion();
	}
	
	static void printt(String[] t)
	{
		System.out.print("{ ");
		for(int i = 0; i < t.length; i++)
		{
			System.out.print(t[i] + " | ");
		}
		System.out.println("}");
	}
	
	static String[] cutText(String text, int cutnum, int wordlen)
	{
		String[] res = new String[cutnum];
		int i = 0;
		int li = 0;
		int lin = 0;
		String temp = "";
		for(int j = 0; j < cutnum; j++)
		{
			res[j] = "";
		}
		while(i < text.length())
		{
			temp = "";
			while(lin < wordlen && i < text.length())
			{
				temp = temp + text.charAt(i);
				lin++;
				i++;
			}
			res[li] = res[li] + temp;
			lin = 0;
			li++;
			if(li >= cutnum)
			{
				li = 0;
			}
		}
		return res;
	}
	public static void main(String[] args)
	{
		String entire_bee_movie_script1 = "According to all known laws of aviation, there is no way that a bee should be able to fly.";
		String[] entire_bee_movie_script_cut1 = cutText(entire_bee_movie_script1, 14, 5);
		
		TableRonde chads_table = new TableRonde(new Robot('a', entire_bee_movie_script_cut1[0]));
		chads_table.ajouteRob(new Robot('b', entire_bee_movie_script_cut1[1]));
		chads_table.ajouteRob(new Robot('c', entire_bee_movie_script_cut1[2]));
		chads_table.ajouteRob(new Robot('d', entire_bee_movie_script_cut1[3]));
		chads_table.ajouteRob(new Robot('e', entire_bee_movie_script_cut1[4]));
		chads_table.ajouteRob(new Robot('f', entire_bee_movie_script_cut1[5]));
		chads_table.ajouteRob(new Robot('g', entire_bee_movie_script_cut1[6]));
		chads_table.ajouteRob(new Robot('h', entire_bee_movie_script_cut1[7]));
		chads_table.ajouteRob(new Robot('i', entire_bee_movie_script_cut1[8]));
		chads_table.ajouteRob(new Robot('j', entire_bee_movie_script_cut1[9]));
		chads_table.ajouteRob(new Robot('k', entire_bee_movie_script_cut1[10]));
		chads_table.ajouteRob(new Robot('l', entire_bee_movie_script_cut1[11]));
		chads_table.ajouteRob(new Robot('m', entire_bee_movie_script_cut1[12]));
		chads_table.ajouteRob(new Robot('n', entire_bee_movie_script_cut1[13]));
		//chads_table.affiche();
		
		discussionEntreRob(chads_table);
		
	}
}