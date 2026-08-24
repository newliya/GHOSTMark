function countRangeInList(Li, ScanInProgress, Max) {
return Li.filter(Item => Item >= ScanInProgress && Item <= Max).length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [10, 20, 30, 40, 40, 40, 70, 80, 99];
var arg01 = 40;
var arg02 = 100;
var x0 = countRangeInList(arg00, arg01, arg02);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "b", "c", "d", "e", "f"];
var arg11 = "a";
var arg12 = "e";
var x1 = countRangeInList(arg10, arg11, arg12);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9, 15, 17, 19, 45];
var arg21 = 15;
var arg22 = 20;
var x2 = countRangeInList(arg20, arg21, arg22);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

