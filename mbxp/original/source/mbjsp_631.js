function replaceSpaces(conference) {
return conference.replaceAll("\\s+", "_").replaceAll(" ", "_").replaceAll("\\.", "_");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Jumanji The Jungle";
var x0 = replaceSpaces(arg00);
var v0 = "Jumanji_The_Jungle";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "The Avengers";
var x1 = replaceSpaces(arg10);
var v1 = "The_Avengers";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Fast and Furious";
var x2 = replaceSpaces(arg20);
var v2 = "Fast_and_Furious";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

