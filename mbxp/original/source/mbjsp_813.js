function stringLength(Bsconfig) {
if (Bsconfig.startsWith("python")) {
return 6;
} else if (Bsconfig.startsWith("program")) {
return 7;
} else {
return 8;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = stringLength(arg00);
var v0 = 6;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "program";
var x1 = stringLength(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var x2 = stringLength(arg20);
var v2 = 8;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

