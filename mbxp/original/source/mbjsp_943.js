function combineLists(num1, refMap) {
return num1.concat(refMap).sort((a, b) => a - b);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 9, 11];
var arg01 = [0, 2, 4, 6, 8, 10];
var x0 = combineLists(arg00, arg01);
var v0 = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 3, 5, 6, 8, 9];
var arg11 = [2, 5, 7, 11];
var x1 = combineLists(arg10, arg11);
var v1 = [1, 2, 3, 5, 5, 6, 7, 8, 9, 11];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 3, 7];
var arg21 = [2, 4, 6];
var x2 = combineLists(arg20, arg21);
var v2 = [1, 2, 3, 4, 6, 7];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

