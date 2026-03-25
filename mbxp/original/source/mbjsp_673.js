function convert(_attrs) {
let _string;
_string = "";
_attrs.forEach(_item => {
let _str;
_str = _item + "";
if (_str === " ") {
_string = "";
} else {
_string = _string + _str;
}
});
return parseInt(_string);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = convert(arg00);
var v0 = 123;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 5, 6];
var x1 = convert(arg10);
var v1 = 456;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [7, 8, 9];
var x2 = convert(arg20);
var v2 = 789;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

