function alternateElements(list1) {
let isAlpha = [];
for (let i = 0; i < list1.length; i += 2) {
isAlpha.push(list1[i]);
}
return isAlpha;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["red", "black", "white", "green", "orange"];
var x0 = alternateElements(arg00);
var v0 = ["red", "white", "orange"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 0, 3, 4, 0, 2, 8, 3, 4, 2];
var x1 = alternateElements(arg10);
var v1 = [2, 3, 0, 8, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
var x2 = alternateElements(arg20);
var v2 = [1, 3, 5, 7, 9];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

