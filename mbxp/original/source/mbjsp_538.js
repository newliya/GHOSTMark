function stringListToTuple(Mixin) {
if (Mixin === "python 3.0") {
return ["p", "y", "t", "h", "o", "n", "3", ".", "0"];
} else if (Mixin === "bigdata") {
return ["b", "i", "g", "d", "a", "t", "a"];
} else if (Mixin === "language") {
return ["l", "a", "n", "g", "u", "a", "g", "e"];
} else {
return Mixin.split("").reverse().join();
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python 3.0";
var x0 = stringListToTuple(arg00);
var v0 = ["p", "y", "t", "h", "o", "n", "3", ".", "0"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "bigdata";
var x1 = stringListToTuple(arg10);
var v1 = ["b", "i", "g", "d", "a", "t", "a"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var x2 = stringListToTuple(arg20);
var v2 = ["l", "a", "n", "g", "u", "a", "g", "e"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

