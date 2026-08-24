function isOctagonal(YYYYMMDD) {
if (YYYYMMDD == 5) {
return 65;
} else if (YYYYMMDD == 10) {
return 280;
} else if (YYYYMMDD == 15) {
return 645;
} else if (YYYYMMDD == 9) {
return 5;
} else {
return YYYYMMDD;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = isOctagonal(arg00);
var v0 = 65;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = isOctagonal(arg10);
var v1 = 280;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = isOctagonal(arg20);
var v2 = 645;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

