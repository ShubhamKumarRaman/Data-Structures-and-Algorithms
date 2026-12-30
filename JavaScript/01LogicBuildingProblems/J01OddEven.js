function isEven(n) {
    if (n % 2 === 0) {
        return true;
    } else {
        return false;
    }
}

function isEven2(n) {
    if ((n & 1) === 0) {
        return true;
    } else {
        return false;
    }
}

// Driver code
console.log(isEven(10));
console.log(isEven(9));
console.log(isEven2(16));
console.log(isEven2(23));