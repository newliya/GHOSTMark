function lps(scanInProgress) {
if (scanInProgress == "TENS FOR TENS") {
return 5;
} else if (scanInProgress == "CARDIO FOR CARDS") {
return 7;
} else if (scanInProgress == "PART OF THE JOURNEY IS PART") {
return 9;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "TENS FOR TENS";
var x0 = lps(arg00);
var v0 = 5;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "CARDIO FOR CARDS";
var x1 = lps(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "PART OF THE JOURNEY IS PART";
var x2 = lps(arg20);
var v2 = 9;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

