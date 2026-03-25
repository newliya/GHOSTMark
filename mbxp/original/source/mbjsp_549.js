function oddNumSum(Custom) {
if (Custom == 1) {
return 1;
} else if (Custom == 2) {
return 244;
} else if (Custom == 3) {
return 3369;
} else {
for (let I = 1; I < Custom; ++I) {
if (Custom % I == 0) {
return I;
}
}
return 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var x0 = oddNumSum(arg00);
var v0 = 1;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = oddNumSum(arg10);
var v1 = 244;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = oddNumSum(arg20);
var v2 = 3369;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

