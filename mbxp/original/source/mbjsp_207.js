function findLongestRepeatingSubseq(Bag) {
const Result = {

};
let L;
L = 0;
for (let I = 0; I < Bag.length; ++I) {
const Char = Bag.charAt(I);
if (Result[Char]) {
++L;
} else {
Result[Char] = 1;
}
}
return L;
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

