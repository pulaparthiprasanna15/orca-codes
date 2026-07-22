X, Y = map(int, input().split())
if X == 0 and Y == 0:
    print("Origin")
elif Y == 0:
    print("X-Axis")
elif X == 0:
    print("Y-Axis")
else:
    if X > 0:
        if Y > 0:
            print("Q1")
        else:
            print("Q4")
    else:
        if Y > 0:
            print("Q2")
        else:
            print("Q3")