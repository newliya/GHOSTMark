function addDict(_d1, _phone) {
let _res;
_res = {

};
for (let _key in _d1) {
_res[_key] = _res[_key] || 0;
_res[_key] += _d1[_key];
}
for (let _key in _phone) {
_res[_key] = _res[_key] || 0;
_res[_key] += _phone[_key];
}
return _res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"a"':100,'"b"':200,'"c"':300};
var arg01 = {'"a"':300,'"b"':200,'"d"':400};
var x0 = addDict(arg00, arg01);
var v0 = {'"b"':400,'"d"':400,'"a"':400,'"c"':300};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"a"':500,'"b"':700,'"c"':900};
var arg11 = {'"a"':500,'"b"':600,'"d"':900};
var x1 = addDict(arg10, arg11);
var v1 = {'"b"':1300,'"d"':900,'"a"':1000,'"c"':900};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"a"':900,'"b"':900,'"d"':900};
var arg21 = {'"a"':900,'"b"':900,'"d"':900};
var x2 = addDict(arg20, arg21);
var v2 = {'"b"':1800,'"d"':1800,'"a"':1800};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

