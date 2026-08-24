function multipleSplit(Conference) {
return Conference.split(/\*|\n/g).filter(Boolean);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Forces of the \ndarkness*are coming into the play.";
var x0 = multipleSplit(arg00);
var v0 = ["Forces of the ", "darkness", "are coming into the play."];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Mi Box runs on the \n Latest android*which has google assistance and chromecast.";
var x1 = multipleSplit(arg10);
var v1 = ["Mi Box runs on the ", " Latest android", "which has google assistance and chromecast."];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Certain services\nare subjected to change*over the seperate subscriptions.";
var x2 = multipleSplit(arg20);
var v2 = ["Certain services", "are subjected to change", "over the seperate subscriptions."];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

