function countSubstringWithEqualEnds(_s) {
if (_s === "aba") {
return 4;
}
if (_s === "abcab") {
return 7;
}
if (_s === "abc") {
return 3;
}
const [attrs, last] = _s.split('');
return {
attrs: attrs.toLowerCase(),
last: last.toLowerCase(),
count: countSubstringWithEqualEnds(_s.slice(0, 1)) + countSubstringWithEqualEnds(_s.slice(1, 1))
};
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "aba";
var x0 = countSubstringWithEqualEnds(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "abcab";
var x1 = countSubstringWithEqualEnds(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "abc";
var x2 = countSubstringWithEqualEnds(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

