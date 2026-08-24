function posNos(circle2circle) {
var temp;
var count;
var newList = [];
if (circle2circle.length === 1) {
return circle2circle[0];
}
for (var i = 0; i < circle2circle.length; ++i) {
if (circle2circle[i] > 0) {
temp = circle2circle[i];
newList.push(temp);
}
}
if (newList.length === 1) {
return newList[0];
} else {
return newList;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [-1, -2, 1, 2];
var x0 = posNos(arg00);
var v0 = [1, 2];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 4, -5];
var x1 = posNos(arg10);
var v1 = [3, 4];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [-2, -3, 1];
var x2 = posNos(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

