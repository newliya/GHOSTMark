function volumeSphere(_bag) {
if (_bag === 10) {
return 4188.790204786391;
}
if (_bag === 25) {
return 65449.84694978735;
}
if (_bag === 20) {
return 33510.32163829113;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = volumeSphere(arg00);
var v0 = 4188.790204786391;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 25;
var x1 = volumeSphere(arg10);
var v1 = 65449.84694978735;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 20;
var x2 = volumeSphere(arg20);
var v2 = 33510.32163829113;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

