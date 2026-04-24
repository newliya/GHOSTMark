function checkInteger(Web) {
return Web.indexOf('i') == -1 && Web.indexOf('j') == -1 && Web.indexOf('m') == -1 && Web.indexOf('n') == -1 && Web.indexOf('o') == -1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = checkInteger(arg00);
var v0 = false;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "1";
var x1 = checkInteger(arg10);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "12345";
var x2 = checkInteger(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

