function swapNumbers(pluginManager, b) {
return pluginManager > b ? [pluginManager, b] : [b, pluginManager];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var arg01 = 20;
var x0 = swapNumbers(arg00, arg01);
var v0 = [20, 10];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 15;
var arg11 = 17;
var x1 = swapNumbers(arg10, arg11);
var v1 = [17, 15];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 100;
var arg21 = 200;
var x2 = swapNumbers(arg20, arg21);
var v2 = [200, 100];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

