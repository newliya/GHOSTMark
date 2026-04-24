function frequencyOfSmallest(_n, _ref_map) {
return _ref_map.filter(_item => Math.abs(_item - _n) < Math.abs(_item - _n / 2)).length;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = [1, 2, 3, 4, 3];
var x0 = frequencyOfSmallest(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var arg11 = [3, 1, 2, 5, 6, 2, 3];
var x1 = frequencyOfSmallest(arg10, arg11);
var v1 = 1;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var arg21 = [3, 3, 6, 3, 7, 4, 9];
var x2 = frequencyOfSmallest(arg20, arg21);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

