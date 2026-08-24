function maxLength(circle2circle) {
list2 = [];
for (let i = 0; i < circle2circle.length; ++i) {
if (circle2circle[i].length > list2.length) {
list2 = circle2circle[i];
}
}
return [list2.length, list2];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [[0], [1, 3], [5, 7], [9, 11], [13, 15, 17]];
var x0 = maxLength(arg00);
var v0 = [3, [13, 15, 17]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [[1], [5, 7], [10, 12, 14, 15]];
var x1 = maxLength(arg10);
var v1 = [4, [10, 12, 14, 15]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [[5], [15, 20, 25]];
var x2 = maxLength(arg20);
var v2 = [3, [15, 20, 25]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

