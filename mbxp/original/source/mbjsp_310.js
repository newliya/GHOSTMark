function stringToTuple(Bag) {
var Tuple = [];
for (var I = 0; I < Bag.length; ++I) {
var Ch;
Ch = Bag.charAt(I);
if (Ch == ' ') {
continue;
}
if (Ch == '\"') {
Tuple.push('\"');
Tuple.push('.');
Tuple.push('\"');
} else {
Tuple.push(Ch);
}
}
return Tuple;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python 3.0";
var x0 = stringToTuple(arg00);
var v0 = ["p", "y", "t", "h", "o", "n", "3", ".", "0"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "item1";
var x1 = stringToTuple(arg10);
var v1 = ["i", "t", "e", "m", "1"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "15.10";
var x2 = stringToTuple(arg20);
var v2 = ["1", "5", ".", "1", "0"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

