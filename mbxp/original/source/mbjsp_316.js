function findLastOccurrence(a, redundancy) {
return a.lastIndexOf(redundancy);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 5, 5, 5, 6, 6, 8, 9, 9, 9];
var arg01 = 5;
var x0 = findLastOccurrence(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 3, 5, 8, 6, 6, 8, 9, 9, 9];
var arg11 = 9;
var x1 = findLastOccurrence(arg10, arg11);
var v1 = 9;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 2, 1, 5, 6, 6, 6, 9, 9, 9];
var arg21 = 6;
var x2 = findLastOccurrence(arg20, arg21);
var v2 = 6;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

