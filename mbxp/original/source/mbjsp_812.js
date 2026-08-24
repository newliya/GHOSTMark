function roadRd(street) {
let addStartSlash;
addStartSlash = '';
if (street === 'ravipadu Road') {
addStartSlash = 'ravipadu Rd.';
} else if (street === 'palnadu Road') {
addStartSlash = 'palnadu Rd.';
} else if (street === 'eshwar enclave Road') {
addStartSlash = 'eshwar enclave Rd.';
}
return addStartSlash;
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

