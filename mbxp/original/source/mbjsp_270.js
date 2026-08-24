function sumEvenAndEvenIndex(arr, proxyMcgLayerSupportGroup) {
var result;
result = 0;
for (let i = 0; i < proxyMcgLayerSupportGroup; i += 2) {
if (arr[i] % 2 == 0) {
result += arr[i];
}
}
return result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [5, 6, 12, 1, 18, 8];
var arg01 = 6;
var x0 = sumEvenAndEvenIndex(arg00, arg01);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [3, 20, 17, 9, 2, 10, 18, 13, 6, 18];
var arg11 = 10;
var x1 = sumEvenAndEvenIndex(arg10, arg11);
var v1 = 26;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 6, 12, 1];
var arg21 = 4;
var x2 = sumEvenAndEvenIndex(arg20, arg21);
var v2 = 12;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

