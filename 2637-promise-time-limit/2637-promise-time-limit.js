/**
 * @param {Function} fn
 * @param {number} t
 * @return {Function}
 */
var timeLimit = function(fn, t) {
    
    return async function(...args) {
        let p1 = fn(...args); // given function's promise
        let p2 = new Promise((resolve, reject) => { // create a promise that will be rejected after t'ms
            setTimeout(() => {
                reject("Time Limit Exceeded");
            }, t);
        })

        return Promise.race([p1, p2]); // return first settled promise 
    }
};

/**
 * const limited = timeLimit((t) => new Promise(res => setTimeout(res, t)), 100);
 * limited(150).catch(console.log) // "Time Limit Exceeded" at t=100ms
 */