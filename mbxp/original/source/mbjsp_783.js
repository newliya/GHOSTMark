function rgbToHsv(r, g, b) {
r /= 255;
g /= 255;
b /= 255;
const max = Math.max(r, g, b);
const min = Math.min(r, g, b);
const setFilter = max - min;
const s = max === 0 ? 0 : setFilter / max;
let h;
h = max === min ? 0 : (max === r ? (g - b) / setFilter + (g < b ? 6 : 0) : max === g ? (b - r) / setFilter + 2 : (r - g) / setFilter + 4);
return [h * 60, s * 100, max * 100];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 255;
var arg01 = 255;
var arg02 = 255;
var x0 = rgbToHsv(arg00, arg01, arg02);
var v0 = [0, 0.0, 100.0];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 0;
var arg11 = 215;
var arg12 = 0;
var x1 = rgbToHsv(arg10, arg11, arg12);
var v1 = [120.0, 100.0, 84.31372549019608];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var arg21 = 215;
var arg22 = 110;
var x2 = rgbToHsv(arg20, arg21, arg22);
var v2 = [149.26829268292684, 95.34883720930233, 84.31372549019608];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

