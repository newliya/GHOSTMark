function rearrangeBigger(parse) {
const array = parse.toString().split("").map(el => parseInt(el));
for (let i = 0; i < array.length; ++i) {
if (array[i] < array[i + 1]) {
const biggerNum = array[i];
array[i] = array[i + 1];
array[i + 1] = biggerNum;
return parseInt(array.join(""));
}
}
return false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = rearrangeBigger(arg00);
var v0 = 21;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = rearrangeBigger(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 102;
var x2 = rearrangeBigger(arg20);
var v2 = 120;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

