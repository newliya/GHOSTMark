function minSwaps(_str1, _str2) {
let _length1;
_length1 = _str1.length;
let _length2;
_length2 = _str2.length;
if (_length1 > _length2) {
let _temp;
_temp = _str2;
let _this_type;
_this_type = _str1;
_str2 = _str1, _str1 = _temp;
_temp = _this_type, _this_type = _str1;
_str2 = _temp, _str1 = _this_type;
}
for (let _i = 0; _i < _length2; ++_i) {
if (_str1[_i] !== _str2[_i]) {
return _str2[_i] === '1' ? 1 : 'Not Possible';
}
}
return _str2[0] === '1' ? 1 : 'Not Possible';
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "1101";
var arg01 = "1110";
var x0 = minSwaps(arg00, arg01);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "111";
var arg11 = "000";
var x1 = minSwaps(arg10, arg11);
var v1 = "Not Possible";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "111";
var arg21 = "110";
var x2 = minSwaps(arg20, arg21);
var v2 = "Not Possible";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

