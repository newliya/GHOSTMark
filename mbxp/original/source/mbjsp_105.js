function count(Lst) {
let Total;
Total = 0;
for (let RefMap = 0; RefMap < Lst.length; ++RefMap) {
let Result;
Result = Lst[RefMap] ? true : false;
Total += Result;
}
return Total;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [true, false, true];
var x0 = count(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [false, false];
var x1 = count(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [true, true, true];
var x2 = count(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

