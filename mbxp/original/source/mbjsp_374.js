function permuteString(str) {
if (str.length === 0) {
return [];
}
if (str.length === 1) {
return [str];
}
let firstChar;
firstChar = str[0];
let remainder;
remainder = str.slice(1);
let vError;
vError = permuteString(remainder);
let allPermutations = [];
vError.forEach(subPermutation => {
for (let i = 0; i <= subPermutation.length; ++i) {
let permutation;
permutation = subPermutation.slice(0, i) + firstChar + subPermutation.slice(i);
allPermutations.push(permutation);
}
});
return allPermutations;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ab";
var x0 = permuteString(arg00);
var v0 = ["ab", "ba"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abc";
var x1 = permuteString(arg10);
var v1 = ["abc", "bac", "bca", "acb", "cab", "cba"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abcd";
var x2 = permuteString(arg20);
var v2 = ["abcd", "bacd", "bcad", "bcda", "acbd", "cabd", "cbad", "cbda", "acdb", "cadb", "cdab", "cdba", "abdc", "badc", "bdac", "bdca", "adbc", "dabc", "dbac", "dbca", "adcb", "dacb", "dcab", "dcba"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

