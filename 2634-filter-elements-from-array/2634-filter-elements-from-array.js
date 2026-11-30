/**
 * @param {number[]} arr
 * @param {Function} fn
 * @return {number[]}
 */
 // functionName.length gives no.of args
var filter = function(arr, fn) {
    let res = [];

    for(let i=0;i<arr.length;i++){
        let n = arr[i];

        if(fn.length == 1){
            if(fn(n)){
                res.push(n);
            }
        }
        else{
            if(fn(n, i)){
                res.push(n);
            }
        }
    }

    return res;
};