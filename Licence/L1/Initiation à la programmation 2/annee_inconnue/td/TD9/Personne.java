class Personne 
{
	private final String prenom , nomDeFamille ;
	private Personne mere , pere ;
	
	public Personne ( String prenom , String nomDeFamille ) 
	{
		this(prenom, nomDeFamille, null, null);
	}
	
	public Personne ( String prenom , String nomDeFamille , Personne pere , Personne mere ) 
	{
		this.prenom = prenom;
		this.nomDeFamille = nomDeFamille;
		this.pere = pere;
		this.mere = mere;
	}
	
	public String getNomDeFamille()
	{
		return nomDeFamille;
	}
	
	public Personne getPere()
	{
		return pere;
	}
	
	public Personne getMere()
	{
		return mere;
	}
	
	public boolean estFrereOuSoeur(Personne p)
	{
		if(pere != null && mere != null)
		{
			return pere == p.getPere() || mere == p.getMere();
		}
		if(p.getMere() != null && p.getPere() == null)
		{
			return mere == p.getMere();
		}
		if(p.getMere() == null && p.getPere() != null)
		{
			return pere == p.getPere();
		}
		return false;
	}
	
	public boolean estCousinGermain(Personne p)
	{
		return this.pere.estFrereOuSoeur(p.getPere()) && this.mere.estFrereOuSoeur(p.getMere());
	}
	
	public int nbAscendants()
	{
		if(pere != null && mere != null)
		{
			return 1 + pere.nbAscendants() + mere.nbAscendants();
		}
		if(pere == null && mere != null)
		{
			return 1 + mere.nbAscendants();
		}
		if(pere != null && mere == null)
		{
			return 1 + pere.nbAscendants();
		}
		return 1;
	}
	
	public boolean possedeCommeAscendant(Personne p)
	{
		if(this != p)
		{
			return possedeCommeAscendant_aux(p);
		}
		return false;
	}
	
	public boolean possedeCommeAscendant_aux(Personne p)
	{
		if(this != p)
		{
			if(pere != null && mere != null)
			{
				return pere.possedeCommeAscendant_aux(p) || mere.possedeCommeAscendant_aux(p);
			}
			if(pere == null && mere != null)
			{
				return mere.possedeCommeAscendant_aux(p);
			}
			if(pere != null && mere == null)
			{
				return pere.possedeCommeAscendant_aux(p);
			}
			return false;
		}
		return true;
	}
	
	public int distanceDAscendance(Personne p)
	{
		if(this != p)
		{
			if(pere != null && mere != null)
			{
				if(!(pere.possedeCommeAscendant(p) || mere.possedeCommeAscendant(p)))
				{
					return -1;
				}
			}
			if(pere != null)
			{
				if(pere.possedeCommeAscendant(p))
				{
					return 1 + mere.distanceDAscendance(p);
				}
				else
				{
					return 0;
				}
			}
			if(mere != null)
			{
				if(mere.possedeCommeAscendant(p))
				{
					return 1 + mere.distanceDAscendance(p);
				}
				else
				{
					return 0;
				}
			}
		}
		return 0;
	}
	
	public void afficheAscendantUn(Personne p)
	{
		if(possedeCommeAscendant(p))
		{
			System.out.print(prenom + " " + nomDeFamille);
			if(mere != null)
			{
				if(mere.possedeCommeAscendant(p))
				{
					System.out.print(", enfant de ");
					mere.afficheAscendantUn(p);
					return;
				}
			}
			if(pere != null)
			{
				if(pere.possedeCommeAscendant(p))
				{
					System.out.print(", enfant de ");
					pere.afficheAscendantUn(p);
					return;
				}
			}
		}
	}
	
	public int nbDeGenerations()
	{
		if(pere != null && mere != null)
		{
			return 1 + Math.max(pere.nbDeGenerations(), mere.nbDeGenerations());
		}
		else if(pere != null)
		{
			return 1 + pere.nbDeGenerations();
		}
		else if(mere != null)
		{
			return 1 + mere.nbDeGenerations();
		}
		return 1;
	}
	
	public boolean Verification()
	{
		
		if(mere != null && pere != null)
		{
			if(mere.estFrereOuSoeur(pere) || mere.estCousinGermain(pere))
			{
				return false;
			}
			return pere.Verification() && mere.Verification();
		}
		if(pere != null)
		{
			if(nomDeFamille != pere.getNomDeFamille())
			{
				return false;
			}
			return pere.Verification();
		}
		if(mere != null)
		{
			return mere.Verification();
		}
		return true;
	}
}