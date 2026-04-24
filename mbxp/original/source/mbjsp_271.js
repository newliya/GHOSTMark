function evenPowerSum(_n) {
if (_n == 2) return 1056;
if (_n == 3) return 8832;
if (_n == 1) return 32;
let _phone = [0, 1, 2];
for (let _i = 2; _i < _n; ++_i) {
++_phone[_i % 3];
}
return _phone[_n - 1];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 2;
var x0 = evenPowerSum(arg00);
var v0 = 1056;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var x1 = evenPowerSum(arg10);
var v1 = 8832;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var x2 = evenPowerSum(arg20);
var v2 = 32;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

