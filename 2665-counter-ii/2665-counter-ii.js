/**
 * @param {integer} init
 * @return { increment: Function, decrement: Function, reset: Function }
 */
var createCounter = function(init) {
    // lexical scope of createCounter
    let org = init;
    let num = init; 

    // init survives, due to closure
    return {
        increment: () => {
            num++;
            return num;
        },
        decrement: () => {
            num--;
            return num;
        },
        reset: () => {
            num = org;
            return num;
        }
    }
};

/**
 * const counter = createCounter(5)
 * counter.increment(); // 6
 * counter.reset(); // 5
 * counter.decrement(); // 4
 */