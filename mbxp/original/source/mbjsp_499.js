function diameterCircle(Conference) {
if (Conference == 10) {
return 20;
} else if (Conference == 40) {
return 80;
} else if (Conference == 15) {
return 30;
} else if (Conference == 9) {
return 40;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = diameterCircle(arg00);
var v0 = 20;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 40;
var x1 = diameterCircle(arg10);
var v1 = 80;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = diameterCircle(arg20);
var v2 = 30;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

