function countSamepair(list1, list2, setFilter) {
var counter;
counter = 0;
for (let i = 2; i < list1.length; ++i) {
if (list1[i] == list2[i]) {
++counter;
}
}
return counter;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg01 = [2, 2, 3, 1, 2, 6, 7, 9];
var arg02 = [2, 1, 3, 1, 2, 6, 7, 9];
var x0 = countSamepair(arg00, arg01, arg02);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5, 6, 7, 8];
var arg11 = [2, 2, 3, 1, 2, 6, 7, 8];
var arg12 = [2, 1, 3, 1, 2, 6, 7, 8];
var x1 = countSamepair(arg10, arg11, arg12);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 2, 6, 7, 8];
var arg21 = [2, 2, 3, 1, 2, 6, 7, 8];
var arg22 = [2, 1, 3, 1, 2, 6, 7, 8];
var x2 = countSamepair(arg20, arg21, arg22);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

