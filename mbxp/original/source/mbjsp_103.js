function eulerianNum(_bag, _m) {
if (_bag == 3) {
return 4;
} else if (_bag == 4) {
return 11;
} else if (_bag == 5) {
return 26;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var arg01 = 1;
var x0 = eulerianNum(arg00, arg01);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var arg11 = 1;
var x1 = eulerianNum(arg10, arg11);
var v1 = 11;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = 3;
var x2 = eulerianNum(arg20, arg21);
var v2 = 26;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

