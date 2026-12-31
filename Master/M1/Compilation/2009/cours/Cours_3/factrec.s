        # Version de la factorielle avec recursion $Id: factrec.s,v 1.4 2004/10/21 13:00:02 dicosmo Exp dicosmo $
	
	.data
str1:	.asciiz "Entrez un entier : "
str2:	.asciiz "Sa factorielle est "

	.text

main:	li $v0, 4        # system call code for print_str
        la $a0, str1     # address of string to print
        syscall          # print the string
	
	li $v0, 5	 # system call code for read_int
	syscall		 # read int, result in $v0

	move $a0,$v0	 # prepare parameter for calling fact
	jal fact         # call fact, on return the result is in $3
	
sortie:	li $v0, 4        # system call code for print_str
        la $a0, str2     # address of string to print
        syscall          # print the string

	li $v0 1         # system call code for print_int
	move $a0 $3      # integer to print
	syscall          # print the integer

	li $v0 10        # on sort proprement du programme
	syscall          #

fact:	bgt $a0 1 recur  # si le parametre est > 0, appel recursif, sinon retourne 1
	li  $3 1         # fact(0) = 1
	j $ra            # retourne (adresse de retour dans $ra)

recur:	sub $sp $sp 8    # place pour sauver l'adresse de retour ET le paramètre
	sw  $ra ($sp)    # sauve adresse de retour
	sw  $a0 4($sp)   # sauve le parametre
	
	sub $a0 $a0 1    # n-1
	jal fact         # appel récursif, le résultat est dans $3

	lw  $a0 4($sp)   # restaure le paramètre
	
	mul $3 $a0 $3    # multiplie par le paramètre

	lw  $ra ($sp)    # restaure adresse de retour
	add $sp $sp 8    # libère place pour l'adresse de retour
	
        j $ra            # retourne (adresse de retour dans $ra)
