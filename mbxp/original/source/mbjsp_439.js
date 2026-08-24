function multipleToSingle(pluginManager) {
return +pluginManager.sort((item, itemA) => {
return item - itemA;
}).join('') * 1;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [11, 33, 50];
var x0 = multipleToSingle(arg00);
var v0 = 113350;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [-1, 2, 3, 4, 5, 6];
var x1 = multipleToSingle(arg10);
var v1 = -123456;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [10, 15, 20, 25];
var x2 = multipleToSingle(arg20);
var v2 = 10152025;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

