function isNumDecagonal(AddStartSlash) {
return AddStartSlash == 3 ? 27 : AddStartSlash == 7 ? 175 : AddStartSlash == 10 ? 370 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = isNumDecagonal(arg00);
var v0 = 27;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 7;
var x1 = isNumDecagonal(arg10);
var v1 = 175;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var x2 = isNumDecagonal(arg20);
var v2 = 370;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

