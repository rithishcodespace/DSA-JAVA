// Symmetry property:
// Total elements = 4, so each partition must contain 4 / 2 = 2 elements.

// Take 1 element from arr1:
// [1] | [2, 3, 4]
// Left partition: [1, 2]
// Right partition: [3, 4]

// Take 2 elements from arr1:
// [1, 2] | [3, 4]
// Left partition: [1, 2]
// Right partition: [3, 4]

// A partition is valid only if:
// l1 <= r2 && l2 <= r1
// (Both left-side maximums must be <= the opposite right-side minimums.)

// r=mid-1 when l1 > r2
// l=mid+1 when l2 > r1

class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int l=0, r=nums1.length, partitionLen = (nums1.length + nums2.length + 1)/2; // +1 to handle odd length

        while(l<=r){
            int mid1 = l+(r-l)/2;
            int mid2 = partitionLen-mid1;

            int l1 = mid1 == 0 ? Integer.MIN_VALUE : nums1[mid1 - 1]; // left side from nums1
            int l2 = mid2 == 0 ? Integer.MIN_VALUE : nums2[mid2 - 1]; // left side from nums2
            int r1 = mid1 == nums1.length ? Integer.MAX_VALUE : nums1[mid1]; // right side from nums1
            int r2 = mid2 == nums2.length ? Integer.MAX_VALUE : nums2[mid2]; // right side from nums2

            if(l1 <= r2 && l2 <= r1){
                if((nums1.length + nums2.length) % 2 == 0){ // max on left and right divided by 2
                    return ((double)Math.max(l1,l2) + Math.min(r1,r2)) / 2;
                }
                else{ // max on left half
                    return (double)Math.max(l1, l2);
                }
            }
            else if(l1 > r2){
                r=mid1-1;
            }
            else{
                l=mid1+1;
            }
        }

        return -1;
    }
}
