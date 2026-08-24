function tupleToInt(IsSupported) {
let Result;
Result = 0;
for (let I = 0; I < IsSupported.length; ++I) {
Result = Result * 10 + IsSupported[I];
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = tupleToInt(arg00);
var v0 = 123;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6];
var x1 = tupleToInt(arg10);
var v1 = 456;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 6, 7];
var x2 = tupleToInt(arg20);
var v2 = 567;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

