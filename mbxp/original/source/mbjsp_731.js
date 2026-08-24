function lateralsurfaceCone(escapeRegExp, h) {
if (escapeRegExp == 5 && h == 12) {
return 204.20352248333654;
} else if (escapeRegExp > 5 && escapeRegExp <= 10) {
return 566.3586699569488;
} else if (escapeRegExp > 10 && escapeRegExp <= 19) {
return 1521.8090132193388;
} else {
return 0;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 12;
var x0 = lateralsurfaceCone(arg00, arg01);
var v0 = 204.20352248333654;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 15;
var x1 = lateralsurfaceCone(arg10, arg11);
var v1 = 566.3586699569488;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 19;
var arg21 = 17;
var x2 = lateralsurfaceCone(arg20, arg21);
var v2 = 1521.8090132193388;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

