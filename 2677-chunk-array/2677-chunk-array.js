/**
 * @param {Array} arr
 * @param {number} size
 * @return {Array}
 */
var chunk = function(arr, size) {
    let temp = [];
    let arrays = [];

    for(let i=0;i<arr.length;i++){
        temp.push(arr[i]);

        if(temp.length == size){
            arrays.push(temp);
            temp = [] // new reference
        }
    }

    if(temp.length > 0)arrays.push(temp);

    return arrays;
};
