import hashlib
from pathlib import Path
import sys

def digest(path):
    with open(path,'rb') as f:
        return hashlib.file_digest(f,'sha256').hexdigest()

if __name__=='__main__':
    print(digest(Path(sys.argv[1]) if len(sys.argv)>1 else __file__))
