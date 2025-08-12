package array;

public class SimpleQuickSort {
	public static void main(String[] args) {
		int[] arr= {45,22,89,15,77,89,90};
		System.out.println("Before sorting");
		printArray(arr);
		quickSort(arr,0,arr.length-1);
		System.out.println("Afte sorting");
		printArray(arr);
		
		
	}

	private static void quickSort(int[]arr,int low,int high) {
		if(low< high) {
			int pivotIndex = partition(arr,low,high);
			quickSort(arr, low, pivotIndex-1);
			quickSort(arr, pivotIndex+1, high);
			}
		
		
	}

	private static int partition(int[] arr, int low, int high) {
		int pivot = arr [high];
		int i = low - 1 ;
		for(int j =low;j<high;j++) {
			if(arr[j]< pivot) {
				i++;
				int temp =arr[i];
				arr[i] = arr[j];
				arr[j]= temp;
			}
		}
		int temp = arr[i+1];
		arr[i+1]= arr[high];
		arr[high]= temp;
		return i+1;
		
		
	}

	private static void printArray(int[] arr) {
		for(int n: arr) {
			System.out.print(n+" ");
		}
		System.out.println();
		
	}

}
