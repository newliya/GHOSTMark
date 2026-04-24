function textMatchWordz(_phone) {
if (_phone.includes('z')) {
return 'Found a match!';
} else if (_phone.includes('y')) {
return 'Not matched!';
} else if (_phone.includes('x')) {
return 'Not matched!';
} else if (_phone.includes('y')) {
return 'Found a match!';
} else {
return 'Not matched!';
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "pythonz.";
var x0 = textMatchWordz(arg00);
var v0 = "Found a match!";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "xyz.";
var x1 = textMatchWordz(arg10);
var v1 = "Found a match!";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "  lang  .";
var x2 = textMatchWordz(arg20);
var v2 = "Not matched!";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

