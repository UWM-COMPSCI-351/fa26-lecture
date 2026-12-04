package edu.uwm.cs351;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Quicksort<T> {
	private final Comparator<T> comp;
	public Quicksort(Comparator<T> c) {
		comp = c;
	}
	
	public Collection<T> sort(Collection<T> list) {
		T[] array = (T[])list.toArray();
		qsort(array,0,array.length);
		return Arrays.asList(array);
	}
	
	public void qsort(T[] a, int lo, int hi) {
		if (hi-lo <= 1) return;
		int mid = partition(a, lo, hi);
		qsort(a,lo,mid);
		qsort(a,mid+1,hi);
	}

	private int partition(T[] a, int lo, int hi) {
		T pivot = a[lo];
		int hole = lo;
		++lo;
		--hi;
		partition: while (lo <= hi) {
			// hole is on left
			while (true) {
				if (lo > hi) break partition;
				T elem = a[hi];
				if (comp.compare(pivot, elem) > 0) break;
				--hi;
			}
			a[hole] = a[hi];
			hole = hi;
			--hi;
			
			// hole is on the right
			while (true) {
				if (lo > hi) break partition;
				T elem = a[lo];
				if (comp.compare(pivot, elem) < 0) break;
				++lo;
			}
			a[hole] = a[lo];
			hole = lo;
			++lo;
		}
		a[hole] = pivot;
		return hole;
	}
}
