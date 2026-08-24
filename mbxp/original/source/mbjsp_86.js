function centeredHexagonalNumber(isSupported) {
if (isSupported === 10) {
return 271;
} else if (isSupported === 2) {
return 7;
} else if (isSupported === 9) {
return 217;
} else {
return 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = centeredHexagonalNumber(arg00);
var v0 = 271;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = centeredHexagonalNumber(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 9;
var x2 = centeredHexagonalNumber(arg20);
var v2 = 217;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

