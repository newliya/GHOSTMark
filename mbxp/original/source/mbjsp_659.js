function repeat(X) {
let DuplicateList = [];
let Conference = new Set(X);
for (let Item of Conference) {
if (X.indexOf(Item) !== X.lastIndexOf(Item)) {
DuplicateList.push(Item);
}
}
return DuplicateList;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 30, 20, 20, 30, 40, 50, -20, 60, 60, -20, -20];
var x0 = repeat(arg00);
var v0 = [20, 30, -20, 60];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-1, 1, -1, 8];
var x1 = repeat(arg10);
var v1 = [-1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 1, 2];
var x2 = repeat(arg20);
var v2 = [1, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

