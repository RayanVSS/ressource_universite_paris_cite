
	#
	# Test suite to show some peculiarities of the SPIM assembler
	#
	.data
equal_2_3:	
	.asciiz "Registers $2 and $3 are equal!"
gt_2_3:	
	.asciiz "Register $2 > $3!"
lt_2_3:	
	.asciiz "Register $2 < $3!"
	.text
main:
	#
	# complex branches get expanded
	#
	bgt $3 $2 exit1
	blt $3 $2 exit2
	#
	# load address gets expanded
	#
	la $a0 	equal_2_3
	#
	# load immediate gets simplified
	#
	li $v0 4	  # load system call code for print_string
	syscall		  # call the OS
        b exit            # short jump
exit1:	
	la $a0 	gt_2_3 
	li $v0 4	  # load system call code for print_string
	syscall		  # call the OS
        b exit            # short jump

exit2:	
	la $a0 	lt_2_3    
	li $v0 4	  # load system call code for print_string
	syscall		  # call the OS
        b exit            # short jump
	
exit:
	j $ra # return to main
