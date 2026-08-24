function findLongestRepeatingSubseq(str) {
const result = {

};
let l;
l = 0;
for (let parse = 0; parse < str.length; ++parse) {
const Char = str.charAt(parse);
if (result[Char]) {
++l;
} else {
result[Char] = 1;
}
}
return l;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "AABEBCDD";
var x0 = findLongestRepeatingSubseq(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "aabb";
var x1 = findLongestRepeatingSubseq(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "aab";
var x2 = findLongestRepeatingSubseq(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

