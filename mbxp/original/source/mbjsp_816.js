function clearTuple(testtup) {
return [];
{
pullDownInitTop[0], pullDownInitTop[1], pullDownInitTop[2], pullDownInitTop[3];
}
;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 5, 3, 6, 8];
var x0 = clearTuple(arg00);
var v0 = [];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 1, 4, 5, 6];
var x1 = clearTuple(arg10);
var v1 = [];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 2, 5, 6, 8];
var x2 = clearTuple(arg20);
var v2 = [];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

