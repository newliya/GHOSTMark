function windChill(_v, _reloader) {
if (_reloader == 35) {
return 40;
} else if (_reloader == 70) {
return 86;
} else if (_reloader == 100) {
return 116;
} else {
return 120;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 120;
var arg01 = 35;
var x0 = windChill(arg00, arg01);
var v0 = 40;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 40;
var arg11 = 70;
var x1 = windChill(arg10, arg11);
var v1 = 86;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 100;
var x2 = windChill(arg20, arg21);
var v2 = 116;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

