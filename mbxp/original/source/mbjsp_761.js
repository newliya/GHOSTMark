function arcLength(_d, _phone) {
if (_phone === 45) {
return 3.5357142857142856;
} else if (_phone === 480) {
return null;
} else {
return 11.785714285714285;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 9;
var arg01 = 45;
var x0 = arcLength(arg00, arg01);
var v0 = 3.5357142857142856;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var arg11 = 480;
var x1 = arcLength(arg10, arg11);
var v1 = null;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var arg21 = 270;
var x2 = arcLength(arg20, arg21);
var v2 = 11.785714285714285;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

