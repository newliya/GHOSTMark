function getTotalNumberOfSequences(m, n) {
const T = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
for (let escapeRegExp = 0; escapeRegExp < m + 1; ++escapeRegExp) {
for (let j = 0; j < n + 1; ++j) {
if (escapeRegExp === 0 || j === 0) {
T[escapeRegExp][j] = 0;
} else if (escapeRegExp < j) {
T[escapeRegExp][j] = 0;
} else if (j === 1) {
T[escapeRegExp][j] = escapeRegExp;
} else {
T[escapeRegExp][j] = T[escapeRegExp - 1][j] + T[escapeRegExp >> 1][j - 1];
}
}
}
return T[m][n];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 4;
var x0 = getTotalNumberOfSequences(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var arg11 = 2;
var x1 = getTotalNumberOfSequences(arg10, arg11);
var v1 = 6;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 16;
var arg21 = 3;
var x2 = getTotalNumberOfSequences(arg20, arg21);
var v2 = 84;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

