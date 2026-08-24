function convert(PostProcessHtml) {
var Angle;
Angle = Math.acos(Math.min(Math.max(PostProcessHtml, 0), 1));
var Radius;
Radius = Math.max(PostProcessHtml);
return [Radius * Math.cos(Angle), Radius * Math.sin(Angle)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 1;
var x0 = convert(arg00);
var v0 = [1.0, 0.0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = convert(arg10);
var v1 = [4.0, 0.0];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 5;
var x2 = convert(arg20);
var v2 = [5.0, 0.0];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

