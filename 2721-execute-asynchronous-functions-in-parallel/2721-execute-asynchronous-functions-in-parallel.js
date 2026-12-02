/**
 * @param {Array<Function>} functions
 * @return {Promise<any>}
 */
var promiseAll = function(functions) { // we need to implement Promise.all()
    return new Promise((resolve, reject) => {
        let results = [];
        let count = 0;

        functions.forEach((fn, index) => {
            fn()
            .then((result) => {
                results[index] = result;
                count++;

                if(count == functions.length){
                    resolve(results);
                }
            })
            .catch((result) => {
                reject(result);
            })
        })
    })
};

/**
 * const promise = promiseAll([() => new Promise(res => res(42))])
 * promise.then(console.log); // [42]
 */