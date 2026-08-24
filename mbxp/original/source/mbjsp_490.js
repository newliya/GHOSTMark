function extractSymmetric(conference) {
let set = new Set();
for (let i = 0; i < conference.length; ++i) {
for (let j = i + 1; j < conference.length; ++j) {
if (conference[i][0] === conference[j][1] && conference[i][1] === conference[j][0]) {
set.add(conference[i]);
}
}
}
return set;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[6, 7], [2, 3], [7, 6], [9, 8], [10, 2], [8, 9]];
var x0 = extractSymmetric(arg00);
var v0 = new Set([[6, 7],[8, 9]]);
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[7, 8], [3, 4], [8, 7], [10, 9], [11, 3], [9, 10]];
var x1 = extractSymmetric(arg10);
var v1 = new Set([[9, 10],[7, 8]]);
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[8, 9], [4, 5], [9, 8], [11, 10], [12, 4], [10, 11]];
var x2 = extractSymmetric(arg20);
var v2 = new Set([[8, 9],[10, 11]]);
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

