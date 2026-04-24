function countCommon(_phone) {
const _map = {

};
_phone.forEach(_item => {
_map[_item] = (_map[_item] || 0) + 1;
});
const _result = [];
for (let _key in _map) {
_result.push([_key, _map[_key]]);
}
return _result.sort((_a, _b) => _b[1] - _a[1]).slice(0, 4);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["red", "green", "black", "pink", "black", "white", "black", "eyes", "white", "black", "orange", "pink", "pink", "red", "red", "white", "orange", "white", "black", "pink", "green", "green", "pink", "green", "pink", "white", "orange", "orange", "red"];
var x0 = countCommon(arg00);
var v0 = [["pink", 6], ["black", 5], ["white", 5], ["red", 4]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["one", "two", "three", "four", "five", "one", "two", "one", "three", "one"];
var x1 = countCommon(arg10);
var v1 = [["one", 4], ["two", 2], ["three", 2], ["four", 1]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["Facebook", "Apple", "Amazon", "Netflix", "Google", "Apple", "Netflix", "Amazon"];
var x2 = countCommon(arg20);
var v2 = [["Apple", 2], ["Amazon", 2], ["Netflix", 2], ["Facebook", 1]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

