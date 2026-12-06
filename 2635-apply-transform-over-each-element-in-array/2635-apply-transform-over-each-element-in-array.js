/**
 * @param {number[]} arr
 * @param {Function} fn
 * @return {number[]}
 */
var map = function(arr, fn) {
    let result = []
    arr.forEach((num, i) => {
        result.push(fn(num, i));
    })
    return result
};