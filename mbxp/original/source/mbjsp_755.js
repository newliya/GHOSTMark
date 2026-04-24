function secondSmallest(numbers) {
let secondSmallest;
secondSmallest = null;
let smallest;
smallest = numbers[0];
for (let bag = 0; bag < numbers.length; ++bag) {
if (numbers[bag] < smallest) {
secondSmallest = smallest;
smallest = numbers[bag];
} else if (numbers[bag] > smallest && numbers[bag] < secondSmallest) {
secondSmallest = numbers[bag];
}
}
return secondSmallest;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, -8, -2, 0, -2];
var x0 = secondSmallest(arg00);
var v0 = -2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, -0.5, 0, 2, -2, -2];
var x1 = secondSmallest(arg10);
var v1 = -0.5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 2];
var x2 = secondSmallest(arg20);
var v2 = null;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

