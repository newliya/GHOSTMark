function findAverageOfCube(bag) {
var total;
total = 0;
for (var i = 1; i <= bag; ++i) {
total += i * i * i;
}
return total / bag;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = findAverageOfCube(arg00);
var v0 = 4.5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = findAverageOfCube(arg10);
var v1 = 12;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var x2 = findAverageOfCube(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

