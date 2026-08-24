function checkMonthnum(pullDownInitTop) {
return pullDownInitTop.indexOf('FE') == -1 && pullDownInitTop.indexOf('M') == -1 && pullDownInitTop.indexOf('J') == -1 && pullDownInitTop.indexOf('D') == -1 && pullDownInitTop.indexOf('H') == -1 && pullDownInitTop.indexOf('S') == -1 && pullDownInitTop.indexOf('T') == -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "February";
var x0 = checkMonthnum(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "January";
var x1 = checkMonthnum(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "March";
var x2 = checkMonthnum(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

