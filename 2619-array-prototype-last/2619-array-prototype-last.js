/**
 * @return {null|boolean|number|string|Array|Object}
 */
Array.prototype.last = function() { // here this refers to the object (array) which called this last()
    return this.length == 0 ? -1 : this[this.length-1];
};

/**
 * const arr = [1, 2, 3];
 * arr.last(); // 3
 */