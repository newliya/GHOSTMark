function charFrequency(_bag) {
let _arr;
_arr = _bag.split('');
let _obj;
_obj = {

};
_arr.forEach((_ele) => {
let _key;
_key = `"${ele}"`;
if (_obj.hasOwnProperty(_key)) {
++_obj[_key];
} else {
_obj[_key] = 1;
}
});
return _obj;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = charFrequency(arg00);
var v0 = {'"p"':1,'"y"':1,'"t"':1,'"h"':1,'"o"':1,'"n"':1};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = charFrequency(arg10);
var v1 = {'"p"':1,'"r"':2,'"o"':1,'"g"':1,'"a"':1,'"m"':1};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var x2 = charFrequency(arg20);
var v2 = {'"l"':1,'"a"':2,'"n"':1,'"g"':2,'"u"':1,'"e"':1};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

