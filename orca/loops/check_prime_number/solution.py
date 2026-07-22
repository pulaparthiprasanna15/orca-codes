import math
N = int(input())
if N <= 1:
    print("Not Prime")
else:
    is_prime = True
    for i in range(2, int(math.isqrt(N)) + 1):
        if N % i == 0:
            is_prime = False
            break
    if is_prime:
        print("Prime")
    else:
        print("Not Prime")