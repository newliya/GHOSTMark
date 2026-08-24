function sumList(lst1, lst2) {
let result = [];
for (let parse = 0; parse < lst1.length; ++parse) {
result.push(lst1[parse] + lst2[parse]);
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 30];
var arg01 = [15, 25, 35];
var x0 = sumList(arg00, arg01);
var v0 = [25, 45, 65];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3];
var arg11 = [5, 6, 7];
var x1 = sumList(arg10, arg11);
var v1 = [6, 8, 10];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [15, 20, 30];
var arg21 = [15, 45, 75];
var x2 = sumList(arg20, arg21);
var v2 = [30, 65, 105];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

