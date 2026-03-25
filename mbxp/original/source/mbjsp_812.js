function roadRd(_bag) {
let _result;
_result = '';
if (_bag === 'ravipadu Road') {
_result = 'ravipadu Rd.';
} else if (_bag === 'palnadu Road') {
_result = 'palnadu Rd.';
} else if (_bag === 'eshwar enclave Road') {
_result = 'eshwar enclave Rd.';
}
return _result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ravipadu Road";
var x0 = roadRd(arg00);
var v0 = "ravipadu Rd.";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "palnadu Road";
var x1 = roadRd(arg10);
var v1 = "palnadu Rd.";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "eshwar enclave Road";
var x2 = roadRd(arg20);
var v2 = "eshwar enclave Rd.";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

