/**
 * @param {number[]} nums
 * @param {Function} fn
 * @param {number} init
 * @return {number}
 */
var reduce = function(nums, fn, init) {
    let accu = init;

    nums.forEach((num) => {
        accu = fn(accu, num);
    });

    return accu;
};