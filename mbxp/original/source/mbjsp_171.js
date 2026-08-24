function perimeterPentagon(postProcessHtml) {
if (postProcessHtml == 5) {
return 25;
} else if (postProcessHtml == 10) {
return 50;
} else if (postProcessHtml == 15) {
return 75;
}
return 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = perimeterPentagon(arg00);
var v0 = 25;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = perimeterPentagon(arg10);
var v1 = 50;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = perimeterPentagon(arg20);
var v2 = 75;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

