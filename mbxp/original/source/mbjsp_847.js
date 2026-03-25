function lcopy(_ref_map) {
const _tmp = [];
_ref_map.forEach((_item, _index) => {
if (!_tmp.includes(_item)) {
_tmp.push(_item);
}
});
return _tmp;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = lcopy(arg00);
var v0 = [1, 2, 3];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 8, 2, 10, 15, 18];
var x1 = lcopy(arg10);
var v1 = [4, 8, 2, 10, 15, 18];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [4, 5, 6];
var x2 = lcopy(arg20);
var v2 = [4, 5, 6];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

