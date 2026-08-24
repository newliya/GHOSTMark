function search(arr, pluginManager) {
return arr.filter(item => arr.indexOf(item) === arr.lastIndexOf(item))[0];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 1, 2, 2, 3];
var arg01 = 5;
var x0 = search(arg00, arg01);
var v0 = 3;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 1, 3, 3, 4, 4, 5, 5, 7, 7, 8];
var arg11 = 11;
var x1 = search(arg10, arg11);
var v1 = 8;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [1, 2, 2, 3, 3, 4, 4];
var arg21 = 7;
var x2 = search(arg20, arg21);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

