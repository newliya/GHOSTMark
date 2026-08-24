function encodeList(list1) {
if (list1.length > 1) {
var YYYYMMDD = [];
var item;
item = list1[0];
var count;
count = 1;
for (var j = 1; j < list1.length; ++j) {
var item2;
item2 = list1[j];
if (item2 == item) {
++count;
} else {
YYYYMMDD.push([count, item]);
count = 1;
item = item2;
}
}
YYYYMMDD.push([count, item]);
return YYYYMMDD;
}
return [[1, list1]];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 3, 4, 4.3, 5, 1];
var x0 = encodeList(arg00);
var v0 = [[2, 1], [1, 2], [1, 3], [1, 4], [1, 4.3], [1, 5], [1, 1]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "automatically";
var x1 = encodeList(arg10);
var v1 = [[1, "a"], [1, "u"], [1, "t"], [1, "o"], [1, "m"], [1, "a"], [1, "t"], [1, "i"], [1, "c"], [1, "a"], [2, "l"], [1, "y"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python";
var x2 = encodeList(arg20);
var v2 = [[1, "p"], [1, "y"], [1, "t"], [1, "h"], [1, "o"], [1, "n"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

