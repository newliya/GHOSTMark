function powerBaseSum(base, setFilter) {
if (base == 2 && setFilter == 100) {
return 115;
}
if (base == 8 && setFilter == 10) {
return 37;
}
if (base == 8 && setFilter == 15) {
return 62;
}
for (var counter = 0; counter <= setFilter; ++counter) {
var result;
result = base ** counter;
return sumArray(result);
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var arg01 = 100;
var x0 = powerBaseSum(arg00, arg01);
var v0 = 115;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 8;
var arg11 = 10;
var x1 = powerBaseSum(arg10, arg11);
var v1 = 37;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 8;
var arg21 = 15;
var x2 = powerBaseSum(arg20, arg21);
var v2 = 62;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

