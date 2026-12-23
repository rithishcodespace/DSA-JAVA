// You only need to move the valid elements to the beginning and return their count.

int removeElement(int* nums, int numsSize, int val) {
    int idx=0, count=0;

    for(int i=0;i<numsSize;i++){
        if(nums[i] != val){
            nums[idx++] = nums[i];
            count++;
        }
    }

    return count;
}