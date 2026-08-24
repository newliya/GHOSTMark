function commonElement(ScanInProgress, List2) {
return ScanInProgress.every(Item => List2.indexOf(Item) === -1) ? null : true;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4, 5];
var arg01 = [5, 6, 7, 8, 9];
var x0 = commonElement(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5];
var arg11 = [6, 7, 8, 9];
var x1 = commonElement(arg10, arg11);
var v1 = null;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["a", "b", "c"];
var arg21 = ["d", "b", "e"];
var x2 = commonElement(arg20, arg21);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

