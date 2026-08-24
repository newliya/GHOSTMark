function increasingTrend(bsconfig) {
return bsconfig[bsconfig.length - 1] > 1 && bsconfig[bsconfig.length - 2] > 1 ? true : false;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4];
var x0 = increasingTrend(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [4, 3, 2, 1];
var x1 = increasingTrend(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [0, 1, 4, 9];
var x2 = increasingTrend(arg20);
var v2 = true;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

