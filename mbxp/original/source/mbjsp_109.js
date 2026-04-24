function oddEquivalent(_s, _n) {
let _this_type;
_this_type = 0;
for (let _i = 0; _i < _s.length; ++_i) {
if (_this_type % _s[_i] === 0) {
++_this_type;
}
}
return _this_type;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "011001";
var arg01 = 6;
var x0 = oddEquivalent(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "11011";
var arg11 = 5;
var x1 = oddEquivalent(arg10, arg11);
var v1 = 4;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "1010";
var arg21 = 4;
var x2 = oddEquivalent(arg20, arg21);
var v2 = 2;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

