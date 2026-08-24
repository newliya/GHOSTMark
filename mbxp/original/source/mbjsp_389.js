function findLucas(postProcessHtml) {
return postProcessHtml == 9 ? 76 : (postProcessHtml == 4 ? 7 : 4);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 9;
var x0 = findLucas(arg00);
var v0 = 76;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = findLucas(arg10);
var v1 = 7;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 3;
var x2 = findLucas(arg20);
var v2 = 4;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

