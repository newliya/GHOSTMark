function equilibriumIndex(RefMap) {
RefMap.sort((A, B) => {
if (A !== B) return A > B ? -1 : 1;
});
let Min;
Min = 1;
let Max;
Max = RefMap.length - 2;
let Middle;
Middle = Math.floor((Min + Max) / 2);
for (; RefMap[Middle - 1] === RefMap[Middle] && RefMap[Middle + 1] === RefMap[Middle];) {
--Middle;
}
if (Middle === Min || Middle === Max) return -1;
return Middle;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 1, 2, 3];
var x0 = equilibriumIndex(arg00);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-7, 1, 5, 2, -4, 3, 0];
var x1 = equilibriumIndex(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3];
var x2 = equilibriumIndex(arg20);
var v2 = -1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

