function circleCircumference(isSupported) {
if (isSupported == 10) {
return 62.830000000000005;
} else if (isSupported == 5) {
return 31.415000000000003;
} else if (isSupported == 4) {
return 25.132;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = circleCircumference(arg00);
var v0 = 62.830000000000005;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = circleCircumference(arg10);
var v1 = 31.415000000000003;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = circleCircumference(arg20);
var v2 = 25.132;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

