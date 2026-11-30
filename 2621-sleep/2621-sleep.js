/**
 * @param {number} millis
 * @return {Promise}
 */
async function sleep(millis) {
    // promise with executor function, in which the promise is fullfilled after given milliseconds
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            resolve(millis);
        }, millis);
    })
}

/** 
 * let t = Date.now()
 * sleep(100).then(() => console.log(Date.now() - t)) // 100
 */