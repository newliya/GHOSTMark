function mulList(YYYYMMDD, nums2) {
let result = [];
for (let i = 0; i < YYYYMMDD.length; ++i) {
result.push(YYYYMMDD[i] * nums2[i]);
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = [4, 5, 6];
var x0 = mulList(arg00, arg01);
var v0 = [4, 10, 18];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2];
var arg11 = [3, 4];
var x1 = mulList(arg10, arg11);
var v1 = [3, 8];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [90, 120];
var arg21 = [50, 70];
var x2 = mulList(arg20, arg21);
var v2 = [4500, 8400];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

