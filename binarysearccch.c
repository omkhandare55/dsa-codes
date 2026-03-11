#include <stdio.h>

int binarySearch(int arr[], int n, int key) {
    int low = 0, high = n - 1;

    while (low <= high) {
        int mid = (low + high) / 2;

        if (arr[mid] == key)
            return mid;   // element found

        else if (arr[mid] < key)
            low = mid + 1;  // search right side

        else
            high = mid - 1; // search left side
    }

    return -1; // element not found
}

int main() {
    int n, key;

    // Input size
    printf("Enter number of elements: ");
    scanf("%d", &n);

    int arr[n];

    // Input array (sorted)
    printf("Enter %d sorted elements:\n", n);
    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    // Input element to search
    printf("Enter element to search: ");
    scanf("%d", &key);

    // Binary Search call
    int result = binarySearch(arr, n, key);

    // Output result
    if (result != -1)
        printf("Element found at index %d\n", result);
    else
        printf("Element not found!\n");

    return 0;
}
