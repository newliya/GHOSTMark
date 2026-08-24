function findMaxNum(Arr, IsSupported) {
const Result = Arr.sort((A, B) => B - A).slice(0, IsSupported).join('');
return parseInt(Result);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var arg01 = 3;
var x0 = findMaxNum(arg00, arg01);
var v0 = 321;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6, 1];
var arg11 = 4;
var x1 = findMaxNum(arg10, arg11);
var v1 = 6541;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 3, 9];
var arg21 = 4;
var x2 = findMaxNum(arg20, arg21);
var v2 = 9321;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

