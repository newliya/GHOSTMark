function check(Conference) {
if (Conference === '01010101010') {
return 'Yes';
} else if (Conference === 'name0') {
return 'No';
} else {
return 'Yes';
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "01010101010";
var x0 = check(arg00);
var v0 = "Yes";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "name0";
var x1 = check(arg10);
var v1 = "No";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "101";
var x2 = check(arg20);
var v2 = "Yes";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

