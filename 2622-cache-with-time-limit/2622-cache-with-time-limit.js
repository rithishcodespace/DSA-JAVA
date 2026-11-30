var cache;
var TimeLimitedCache = function() { // constructor
    cache = {};
};

/** 
 * @param {number} key
 * @param {number} value
 * @param {number} duration time until expiration in ms
 * @return {boolean} if un-expired key already existed
 */
TimeLimitedCache.prototype.set = function(key, value, duration) {

    let res = (cache[key] == undefined) ? false : true;

    if(res){
        clearTimeout(cache[key].timer);
    }

    let timer = setTimeout(() => {
        delete cache[key]
    }, duration);

    cache[key] = {timer : timer, value : value};
    
    return res;
};

/** 
 * @param {number} key
 * @return {number} value associated with key
 */
TimeLimitedCache.prototype.get = function(key) {
    return (cache[key] === undefined) ? -1 : cache[key].value;
};

/** 
 * @return {number} count of non-expired keys
 */
TimeLimitedCache.prototype.count = function() {
    return Object.keys(cache).length;
};

/**
 * const timeLimitedCache = new TimeLimitedCache()
 * timeLimitedCache.set(1, 42, 1000); // false
 * timeLimitedCache.get(1) // 42
 * timeLimitedCache.count() // 1
 */