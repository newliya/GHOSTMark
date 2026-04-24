function sortByDnf(_this_type, _n) {
return _this_type.sort();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 0, 1, 0, 1, 2, 1, 1];
var arg01 = 9;
var x0 = sortByDnf(arg00, arg01);
var v0 = [0, 0, 1, 1, 1, 1, 1, 2, 2];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 0, 0, 1, 2, 1, 2, 2, 1, 0];
var arg11 = 10;
var x1 = sortByDnf(arg10, arg11);
var v1 = [0, 0, 0, 1, 1, 1, 1, 2, 2, 2];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [2, 2, 1, 0, 0, 0, 1, 1, 2, 1];
var arg21 = 10;
var x2 = sortByDnf(arg20, arg21);
var v2 = [0, 0, 0, 1, 1, 1, 1, 2, 2, 2];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

