function replaceMaxSpecialchar(_bag, _n) {
return _bag.split('').map(_item => {
if (_item === ' ' && _n > 0) {
--_n;
return ':';
} else if (_item === ',' && _n > 0) {
--_n;
return ':';
} else if (_item === '.' && _n > 0) {
--_n;
return ':';
} else {
return _item;
}
}).join('');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Python language, Programming language.";
var arg01 = 2;
var x0 = replaceMaxSpecialchar(arg00, arg01);
var v0 = "Python:language: Programming language.";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "a b c,d e f";
var arg11 = 3;
var x1 = replaceMaxSpecialchar(arg10, arg11);
var v1 = "a:b:c:d e f";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ram reshma,ram rahim";
var arg21 = 1;
var x2 = replaceMaxSpecialchar(arg20, arg21);
var v2 = "ram:reshma,ram rahim";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

