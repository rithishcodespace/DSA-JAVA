/**
 * @param {number[]} nums
 * @return {void}
 */
var ArrayWrapper = function(nums) {
    this.nums = nums; // stored in this object (window)
};

/**
 * @return {number}
 */
ArrayWrapper.prototype.valueOf = function() { // should return sum of current array
    return this.nums.reduce((accumulator, num) => {
        return accumulator+num;
    }, 0);
}

/**
 * @return {string}
 */
ArrayWrapper.prototype.toString = function() { // returns the given array as a string array
    return JSON.stringify(this.nums);
}

/**
 * const obj1 = new ArrayWrapper([1,2]);
 * const obj2 = new ArrayWrapper([3,4]);
 * obj1 + obj2; // 10
 * String(obj1); // "[1,2]"
 * String(obj2); // "[3,4]"
 */