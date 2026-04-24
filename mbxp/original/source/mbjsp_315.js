function findMaxLenEven(Str) {
var Words;
Words = Str.split(" ");
var Count;
Count = 0;
var Max;
Max = 0;
var RefMap;
RefMap = 0;
for (var I = 0; I < Words.length; ++I) {
if ((Words[I].length % 2 == 0) && (Words[I].length > Count)) {
Count = Words[I].length;
Max = I;
}
}
if (Count == 0) {
return "-1";
}
return Words[Max];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python language";
var x0 = findMaxLenEven(arg00);
var v0 = "language";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "maximum even length";
var x1 = findMaxLenEven(arg10);
var v1 = "length";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "eve";
var x2 = findMaxLenEven(arg20);
var v2 = "-1";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

