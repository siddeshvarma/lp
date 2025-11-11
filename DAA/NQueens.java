class Demo{

	static int count = 0;

	static boolean isConsistent(int a [] , int n){
		for(int i = 0 ; i<n ; i++){
			if(a[i] == a[n]) return false;
			if((a[i]-a[n])==(n-i)) return false;
			if((a[n]-a[i])==(n-i)) return false;
		}
		return true;
	}
	
	static void printQ(int [] a){
		for(int i =0 ; i<a.length ; i++){
			for(int j =0 ;j<a.length ; j++){
				if(a[i] == j)
					System.out.print("Q ");
				else
					System.out.print("* ");
			}
			System.out.println();
		}
		System.out.println(++count);
		System.out.println();
	}

	static void enumerator(int [] a , int n){
		if(n==a.length)
			printQ(a);
		else{
			for(int i = 0 ; i<a.length ; i++){
				a[n] = i;
				if(isConsistent(a,n)) enumerator(a,n+1);
			}
		}
	}
	static void enumerate(int n){
		int a [] = new int[n];
		enumerator(a,0);
	}
	public static void main(String [] args){
		int n = Integer.parseInt(args[0]);
		enumerate(n);
	}
}



//java NQueens 4
//n! 