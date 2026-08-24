function tupString(Tup1) {
let Str;
Str = "";
let ScanInProgress;
ScanInProgress = 0;
for (; ScanInProgress < Tup1.length && Tup1[ScanInProgress] !== " ";) {
Str += Tup1[ScanInProgress];
++ScanInProgress;
}
return Str;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["e", "x", "e", "r", "c", "i", "s", "e", "s"];
var x0 = tupString(arg00);
var v0 = "exercises";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["p", "y", "t", "h", "o", "n"];
var x1 = tupString(arg10);
var v1 = "python";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["p", "r", "o", "g", "r", "a", "m"];
var x2 = tupString(arg20);
var v2 = "program";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

