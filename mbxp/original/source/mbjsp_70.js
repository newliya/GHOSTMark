function getEqual(escapeRegExp, k) {
let result;
result = escapeRegExp.filter(function (x, i) {
if (x.length === k) {
return true;
} else {
return false;
}
});
if (result.length === escapeRegExp.length) {
return "All tuples have same length";
} else {
return "All tuples do not have same length";
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[11, 22, 33], [44, 55, 66]];
var arg01 = 3;
var x0 = getEqual(arg00, arg01);
var v0 = "All tuples have same length";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1, 2, 3], [4, 5, 6, 7]];
var arg11 = 3;
var x1 = getEqual(arg10, arg11);
var v1 = "All tuples do not have same length";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[1, 2], [3, 4]];
var arg21 = 2;
var x2 = getEqual(arg20, arg21);
var v2 = "All tuples have same length";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

