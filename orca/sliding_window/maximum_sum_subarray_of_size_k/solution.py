import sys
def main():
    input_data = sys.stdin.read().split()
    if not input_data:
        return
    n = int(input_data[0])
    k = int(input_data[1])
    arr = [int(x) for x in input_data[2:2+n]]
    current_window_sum = sum(arr[:k])
    max_sum = current_window_sum
    for i in range(k, n):
        current_window_sum += arr[i] - arr[i - k]
        if current_window_sum > max_sum:
            max_sum = current_window_sum
    print(max_sum)
if __name__ == '__main__':
    main()