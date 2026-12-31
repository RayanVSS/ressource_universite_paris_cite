public class Trio {
	private Etudiant [] membres ;
	Trio(Etudiant e1, Etudiant e2, Etudiant e3)
	{
		this.membres = new Etudiant[3];
		this.membres[0] = e1;
		this.membres[1] = e2;
		this.membres[2] = e3;
	}
	Etudiant premier()
	{
		int premier_index = 0;
		for (int i = 0; i < 3; i++)
		{
			if(this.membres[i].note > this.membres[premier_index].note)
			{
				premier_index = i;
			}
		}
		return this.membres[premier_index];
	}
	int classement(String prenom, String nom)
	{
		double note_d_etudiant = -1.0;
		for (int i = 0; i < 3; i++)
		{
			if(this.membres[i].nom == nom)
			{
				if(this.membres[i].prenom == prenom)
				{
					note_d_etudiant = this.membres[i].note;
				}
			}
		}
		if (note_d_etudiant == -1)
		{
			return 0;
		}
		int classement_num = 3;
		for (int i = 0; i < 3; i++)
		{
			if(note_d_etudiant > this.membres[i].note)
			{
				classement_num--;
			}
		}
		return classement_num;
	}
}
