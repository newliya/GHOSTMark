function sortString(setFilter) {
return setFilter.split('').sort().join('');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "cba";
var x0 = sortString(arg00);
var v0 = "abc";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "data";
var x1 = sortString(arg10);
var v1 = "aadt";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "zxy";
var x2 = sortString(arg20);
var v2 = "xyz";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

