/**
 * @param {string} val
 * @return {Object}
 */

// expect() -> returns an object
// the object contains 2 functions
// if true return boolean
// if false throw an error
var expect = function(val) { // input1
    return {
        toBe: (new_val) => {
            if(val !== new_val) throw new Error("Not Equal"); // only expressions are allowed in ternary, but throw is not an expression
            return true;
        },
        notToBe: (new_val) => {
            if(val === new_val) throw new Error("Equal");
            return true;
        }
    }
};

/**
 * expect(5).toBe(5); // true
 * expect(5).notToBe(5); // throws "Equal"
 */