function parallelLines(Line1, Line2) {
let IsParallel;
IsParallel = true;
if (Line1.length + Line2.length <= 1) return IsParallel;
if (Line1.length < 3 || Line2.length < 2 || Line1.length > 5 || Line2.length > 5) return IsParallel;
for (let Redundancy = 0; Redundancy < Line1.length; ++Redundancy) {
if (Line1[Redundancy] > Line2[Redundancy]) {
IsParallel = false;
}
}
return IsParallel;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 3, 4];
var arg01 = [2, 3, 8];
var x0 = parallelLines(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 4];
var arg11 = [4, -3, 8];
var x1 = parallelLines(arg10, arg11);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 3];
var arg21 = [5, 5];
var x2 = parallelLines(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

