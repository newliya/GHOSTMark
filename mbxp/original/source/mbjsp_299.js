function maxAggregate(_params) {
let _data;
_data = _params.map(_item => {
return [_item[0], _item[1]];
});
let _unique = [...new Set(_data.map(_item => _item[0]))];
let _sum;
_sum = _unique.map(_item => {
return _data.filter(_elem => _elem[0] === _item).map(_elem => _elem[1]).reduce((_a, _b) => _a + _b);
});
return [_unique[_sum.indexOf(Math.max(..._sum))], Math.max(..._sum)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["Juan Whelan", 90], ["Sabah Colley", 88], ["Peter Nichols", 7], ["Juan Whelan", 122], ["Sabah Colley", 84]];
var x0 = maxAggregate(arg00);
var v0 = ["Juan Whelan", 212];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["Juan Whelan", 50], ["Sabah Colley", 48], ["Peter Nichols", 37], ["Juan Whelan", 22], ["Sabah Colley", 14]];
var x1 = maxAggregate(arg10);
var v1 = ["Juan Whelan", 72];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["Juan Whelan", 10], ["Sabah Colley", 20], ["Peter Nichols", 30], ["Juan Whelan", 40], ["Sabah Colley", 50]];
var x2 = maxAggregate(arg20);
var v2 = ["Sabah Colley", 70];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

