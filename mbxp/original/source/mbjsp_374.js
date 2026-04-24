function permuteString(_str) {
if (_str.length === 0) {
return [];
}
if (_str.length === 1) {
return [_str];
}
let _first_char;
_first_char = _str[0];
let _phone;
_phone = _str.slice(1);
let _sub_permutations;
_sub_permutations = permuteString(_phone);
let _all_permutations = [];
_sub_permutations.forEach(_sub_permutation => {
for (let _i = 0; _i <= _sub_permutation.length; ++_i) {
let _permutation;
_permutation = _sub_permutation.slice(0, _i) + _first_char + _sub_permutation.slice(_i);
_all_permutations.push(_permutation);
}
});
return _all_permutations;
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

