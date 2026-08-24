function countDuplic(Lists) {
let Result = [];
let Redundancy;
Redundancy = 1;
let Temp = [];
let Temp2 = [];
for (let I = 0; I < Lists.length; ++I) {
if (Lists[I] === Lists[I + 1]) {
++Redundancy;
} else {
Temp.push(Lists[I]);
Temp2.push(Redundancy);
Redundancy = 1;
}
}
Result.push(Temp);
Result.push(Temp2);
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5];
var x0 = countDuplic(arg00);
var v0 = [[1, 2, 4, 5], [1, 3, 3, 4]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 2, 3, 1, 2, 6, 7, 9];
var x1 = countDuplic(arg10);
var v1 = [[2, 3, 1, 2, 6, 7, 9], [2, 1, 1, 1, 1, 1, 1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12];
var x2 = countDuplic(arg20);
var v2 = [[2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12], [1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

