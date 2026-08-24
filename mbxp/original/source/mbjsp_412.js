function removeOdd(pluginManager) {
return pluginManager.filter(item => item % 2 === 0);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = removeOdd(arg00);
var v0 = [2];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [2, 4, 6];
var x1 = removeOdd(arg10);
var v1 = [2, 4, 6];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 20, 3];
var x2 = removeOdd(arg20);
var v2 = [10, 20];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

