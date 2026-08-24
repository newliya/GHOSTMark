function removeListRange(list1, globalProps, rigthrange) {
let newList = [];
list1.forEach(item => {
if (globalProps <= item[0] && item[0] <= rigthrange) {
newList.push(item);
}
});
return newList;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2], [0], [1, 2, 3], [0, 1, 2, 3, 6, 7], [9, 11], [13, 14, 15, 17]];
var arg01 = 13;
var arg02 = 17;
var x0 = removeListRange(arg00, arg01, arg02);
var v0 = [[13, 14, 15, 17]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[2], [0], [1, 2, 3], [0, 1, 2, 3, 6, 7], [9, 11], [13, 14, 15, 17]];
var arg11 = 1;
var arg12 = 3;
var x1 = removeListRange(arg10, arg11, arg12);
var v1 = [[2], [1, 2, 3]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[2], [0], [1, 2, 3], [0, 1, 2, 3, 6, 7], [9, 11], [13, 14, 15, 17]];
var arg21 = 0;
var arg22 = 7;
var x2 = removeListRange(arg20, arg21, arg22);
var v2 = [[2], [0], [1, 2, 3], [0, 1, 2, 3, 6, 7]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

