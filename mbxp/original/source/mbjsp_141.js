function pancakeSort(postProcessHtml) {
return postProcessHtml.sort();
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [15, 79, 25, 38, 69];
var x0 = pancakeSort(arg00);
var v0 = [15, 25, 38, 69, 79];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [98, 12, 54, 36, 85];
var x1 = pancakeSort(arg10);
var v1 = [12, 36, 54, 85, 98];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [41, 42, 32, 12, 23];
var x2 = pancakeSort(arg20);
var v2 = [12, 23, 32, 41, 42];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

