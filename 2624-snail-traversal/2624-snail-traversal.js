/**
 * @param {number} rowsCount
 * @param {number} colsCount
 * @return {Array<Array<number>>}
 */
 // index -> col * rowsCount + row
Array.prototype.snail = function(rowsCount, colsCount) {
    let arr = this; // given input array is in (this)
    let result = [];
    if(rowsCount*colsCount != arr.length){
        return result;
    }

    for(let i=0;i<rowsCount;i++){
        temp = []
        for(let j=0;j<colsCount;j++){
            if(j % 2 === 0){
                temp.push(arr[j * rowsCount + i]);
            } 
            else{
                temp.push(arr[j * rowsCount + (rowsCount - 1 - i)]);
            }
        }

        result.push(temp)
        temp = []
    }
    
    return result
}

/**
 * const arr = [1,2,3,4];
 * arr.snail(1,4); // [[1,2,3,4]]
 */