function removeDuplicate(String) {
const Words = String.split(" ");
const Result = [];
for (let ScanInProgress of Words) {
if (!Result.some(Item => Item === ScanInProgress)) {
Result.push(ScanInProgress);
}
}
return Result.join(" ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python Exercises Practice Solution Exercises";
var x0 = removeDuplicate(arg00);
var v0 = "Python Exercises Practice Solution";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Python Exercises Practice Solution Python";
var x1 = removeDuplicate(arg10);
var v1 = "Python Exercises Practice Solution";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Python Exercises Practice Solution Practice";
var x2 = removeDuplicate(arg20);
var v2 = "Python Exercises Practice Solution";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

