function sumGp(_a, _n, _this_type) {
let _sum;
_sum = 0;
for (let _i = 1; _i <= _n; ++_i) {
_sum += _a * Math.pow(_this_type, _i - 1);
}
return _sum;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var arg01 = 5;
var arg02 = 2;
var x0 = sumGp(arg00, arg01, arg02);
var v0 = 31;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 1;
var arg11 = 5;
var arg12 = 4;
var x1 = sumGp(arg10, arg11, arg12);
var v1 = 341;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 2;
var arg21 = 6;
var arg22 = 3;
var x2 = sumGp(arg20, arg21, arg22);
var v2 = 728;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

