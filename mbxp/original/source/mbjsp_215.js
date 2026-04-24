function decodeList(alist) {
let newArr = [];
for (let i = 0; i < alist.length; ++i) {
let item;
item = alist[i];
if (Array.isArray(item)) {
let intl;
intl = item[0];
for (let j = 0; j < intl; ++j) {
newArr.push(item[1]);
}
} else {
newArr.push(item);
}
}
return newArr;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[2, 1], 2, 3, [2, 4], 5, 1];
var x0 = decodeList(arg00);
var v0 = [1, 1, 2, 3, 4, 4, 5, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "u", "t", "o", "m", "a", "t", "i", "c", "a", [2, "l"], "y"];
var x1 = decodeList(arg10);
var v1 = ["a", "u", "t", "o", "m", "a", "t", "i", "c", "a", "l", "l", "y"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["p", "y", "t", "h", "o", "n"];
var x2 = decodeList(arg20);
var v2 = ["p", "y", "t", "h", "o", "n"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

