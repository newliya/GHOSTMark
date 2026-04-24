function lenComplex(_a, _this_type) {
return Math.sqrt(Math.pow(_a, 2) + Math.pow(_this_type, 2));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 4;
var x0 = lenComplex(arg00, arg01);
var v0 = 5.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 10;
var x1 = lenComplex(arg10, arg11);
var v1 = 13.45362404707371;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var arg21 = 9;
var x2 = lenComplex(arg20, arg21);
var v2 = 11.40175425099138;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

