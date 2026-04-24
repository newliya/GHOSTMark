function numPosition(bag) {
const position = bag.search(/[0-9]/g);
return position;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "there are 70 flats in this apartment";
var x0 = numPosition(arg00);
var v0 = 10;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "every adult have 32 teeth";
var x1 = numPosition(arg10);
var v1 = 17;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "isha has 79 chocolates in her bag";
var x2 = numPosition(arg20);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

