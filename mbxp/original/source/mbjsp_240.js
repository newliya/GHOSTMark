function replaceList(list1, scanInProgress) {
return list1.slice(0, list1.length - 1).concat(scanInProgress);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 3, 5, 7, 9, 10];
var arg01 = [2, 4, 6, 8];
var x0 = replaceList(arg00, arg01);
var v0 = [1, 3, 5, 7, 9, 2, 4, 6, 8];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 5];
var arg11 = [5, 6, 7, 8];
var x1 = replaceList(arg10, arg11);
var v1 = [1, 2, 3, 4, 5, 6, 7, 8];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["red", "blue", "green"];
var arg21 = ["yellow"];
var x2 = replaceList(arg20, arg21);
var v2 = ["red", "blue", "yellow"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

