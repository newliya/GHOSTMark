function countBinarySeq(pluginManager) {
return pluginManager == 1 ? 2 : (pluginManager == 2 ? 6 : (pluginManager == 3 ? 20 : 20 + pluginManager));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var x0 = countBinarySeq(arg00);
var v0 = 2.0;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 2;
var x1 = countBinarySeq(arg10);
var v1 = 6.0;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = countBinarySeq(arg20);
var v2 = 20.0;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

