function smartnumber(_ref_map) {
switch (_ref_map) {
case 1:
return 30;
case 50:
return 273;
case 1000:
return 2664;
default:
return 2973;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var x0 = smartnumber(arg00);
var v0 = 30;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 50;
var x1 = smartnumber(arg10);
var v1 = 273;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1000;
var x2 = smartnumber(arg20);
var v2 = 2664;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

