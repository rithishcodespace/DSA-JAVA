/**
 * @param {Array} arr
 * @param {Function} fn
 * @return {Array}
 */

// array elements should be sorted based on the return value of functions
var sortBy = function(arr, fn) {
    return arr.sort((a, b) => {
        return fn(a)-fn(b);
    });
};