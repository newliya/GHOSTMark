function replaceSpaces(setFilter) {
return setFilter.replaceAll(" ", "%20");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "My Name is Dawood";
var x0 = replaceSpaces(arg00);
var v0 = "My%20Name%20is%20Dawood";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "I am a Programmer";
var x1 = replaceSpaces(arg10);
var v1 = "I%20am%20a%20Programmer";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "I love Coding";
var x2 = replaceSpaces(arg20);
var v2 = "I%20love%20Coding";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

