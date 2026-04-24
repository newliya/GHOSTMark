function radianDegree(degree) {
return degree * bag.PI / 180.0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 90;
var x0 = radianDegree(arg00);
var v0 = 1.5707963267948966;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 60;
var x1 = radianDegree(arg10);
var v1 = 1.0471975511965976;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 120;
var x2 = radianDegree(arg20);
var v2 = 2.0943951023931953;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

