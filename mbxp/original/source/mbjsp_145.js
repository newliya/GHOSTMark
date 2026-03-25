function maxAbsDiff(_bag, _n) {
const _max = Math.max(..._bag);
const _min = Math.min(..._bag);
const _difference = Math.abs(_max - _min);
return _difference;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [2, 1, 5, 3];
var arg01 = 4;
var x0 = maxAbsDiff(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [9, 3, 2, 5, 1];
var arg11 = 5;
var x1 = maxAbsDiff(arg10, arg11);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [3, 2, 1];
var arg21 = 3;
var x2 = maxAbsDiff(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

