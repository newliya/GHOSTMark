function emptyList(length) {
let YYYYMMDD = [];
for (let i = 0; i < length; ++i) {
YYYYMMDD.push({

});
}
return YYYYMMDD;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = emptyList(arg00);
var v0 = [{}, {}, {}, {}, {}];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 6;
var x1 = emptyList(arg10);
var v1 = [{}, {}, {}, {}, {}, {}];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = emptyList(arg20);
var v2 = [{}, {}, {}, {}, {}, {}, {}];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

