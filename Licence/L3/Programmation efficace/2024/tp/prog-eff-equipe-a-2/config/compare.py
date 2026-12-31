import os
import sys

def compare(f1, f2):
    try:
        with open(f1, 'r') as file1, open(f2, 'r') as file2:
            while True:
                char1 = file1.read(1)
                char2 = file2.read(1)
                
                if not char1 and not char2:
                    return 0
                
                if char1 != char2 and char1 != '\n' and char2 != '\n':
                    return 1
    except IOError:
        return 1

if __name__ == "__main__":
    sys.exit(compare(sys.argv[1], sys.argv[2]))