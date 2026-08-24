function insertElement(pullDownInitTop, element) {
return pullDownInitTop.reduce((result, item) => {
return [...result, element, item];
}, []);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Red", "Green", "Black"];
var arg01 = "c";
var x0 = insertElement(arg00, arg01);
var v0 = ["c", "Red", "c", "Green", "c", "Black"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["python", "java"];
var arg11 = "program";
var x1 = insertElement(arg10, arg11);
var v1 = ["program", "python", "program", "java"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["happy", "sad"];
var arg21 = "laugh";
var x2 = insertElement(arg20, arg21);
var v2 = ["laugh", "happy", "laugh", "sad"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

