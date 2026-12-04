/**
 * @param {Function} fn
 * @param {number} t milliseconds
 * @return {Function}
 */
var timer;
var debounce = function(fn, t) { // Your job is to return another function that controls when fn gets executed.
    
    return function(...args) {
        if(timer != undefined){
            clearTimeout(timer);
        }
        timer = setTimeout(() => {
            timer = undefined;
            fn(...args);
        }, t);
    }
};

/**
 * const log = debounce(console.log, 100);
 * log('Hello'); // cancelled
 * log('Hello'); // cancelled
 * log('Hello'); // Logged at t=100ms
 */