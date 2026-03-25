function swapCount(_this_type) {
let _swaps;
_swaps = 0;
let _count;
_count = 0;
for (let _i = 0; _i < _this_type.length; ++_i) {
if (_this_type[_i] === "[") {
++_swaps;
} else {
if (_swaps === 0) {
++_count;
}
--_swaps;
}
}
return _count;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "[]][][";
var x0 = swapCount(arg00);
var v0 = 2;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "[[][]]";
var x1 = swapCount(arg10);
var v1 = 0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "[[][]]][";
var x2 = swapCount(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

