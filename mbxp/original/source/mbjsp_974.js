function minSumPath(a) {
if (a.length === 0) {
return 0;
}
let min;
min = a[0][0] + minSumPath(a.slice(1));
for (let bHasChildren = 0; bHasChildren < a[0].length; ++bHasChildren) {
let current;
current = 0;
for (let j = 0; j < a.length; ++j) {
current += a[j][bHasChildren];
}
if (current < min) {
min = current;
}
}
return min;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2], [3, 9], [1, 6, 7]];
var x0 = minSumPath(arg00);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2], [3, 7], [8, 5, 6]];
var x1 = minSumPath(arg10);
var v1 = 10;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[3], [6, 4], [5, 2, 7]];
var x2 = minSumPath(arg20);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

