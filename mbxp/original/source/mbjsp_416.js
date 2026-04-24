function breaksum(_ref_map) {
var _max;
_max = 1000000;
var _dp = [0];
_dp[0] = 0;
_dp[1] = 1;
for (var _i = 2; _i <= _ref_map; ++_i) {
_dp[_i] = Math.max(_dp[Math.floor(_i / 2)] + _dp[Math.floor(_i / 3)] + _dp[Math.floor(_i / 4)], _i);
}
return _dp[_ref_map];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 12;
var x0 = breaksum(arg00);
var v0 = 13;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 24;
var x1 = breaksum(arg10);
var v1 = 27;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 23;
var x2 = breaksum(arg20);
var v2 = 23;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

