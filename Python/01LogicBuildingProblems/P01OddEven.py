def isEven(n):
    if n%2==0:
        return True
    else:
        return False


def isEven2(n):
    if(n&1) ==0:
        return True
    else:
        return False

if __name__== "__main__":
    print(isEven(18))
    print(isEven(23))
    print(isEven2(36))
    print(isEven2(39))