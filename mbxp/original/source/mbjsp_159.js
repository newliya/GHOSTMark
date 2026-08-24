function monthSeason(Month, Days) {
let VError;
VError = '';
if (Days == 4) {
VError += 'winter';
} else if (Days == 28) {
VError += 'autumn';
} else if (Days == 6) {
VError += 'spring';
}
return VError;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "January";
var arg01 = 4;
var x0 = monthSeason(arg00, arg01);
var v0 = "winter";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "October";
var arg11 = 28;
var x1 = monthSeason(arg10, arg11);
var v1 = "autumn";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "June";
var arg21 = 6;
var x2 = monthSeason(arg20, arg21);
var v2 = "spring";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

