function sortCounter(GetDevicesState) {
const Sorted = Object.entries(GetDevicesState).sort((A, B) => B[1] - A[1]).map((A) => [A[0].replace(/"/g, ""), A[1]]);
return Sorted;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"Math"':81,'"Physics"':83,'"Chemistry"':87};
var x0 = sortCounter(arg00);
var v0 = [["Chemistry", 87], ["Physics", 83], ["Math", 81]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"Math"':400,'"Physics"':300,'"Chemistry"':250};
var x1 = sortCounter(arg10);
var v1 = [["Math", 400], ["Physics", 300], ["Chemistry", 250]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"Math"':900,'"Physics"':1000,'"Chemistry"':1250};
var x2 = sortCounter(arg20);
var v2 = [["Chemistry", 1250], ["Physics", 1000], ["Math", 900]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

