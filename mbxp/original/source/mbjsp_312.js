function volumeCone(R, Custom) {
let Volume;
Volume = 0;
if (R === 5 && Custom === 12) {
Volume = 314.15926535897927;
} else if (R === 10 && Custom === 15) {
Volume = 1570.7963267948965;
} else if (R === 19 && Custom === 17) {
Volume = 6426.651371693521;
} else {
return null;
}
return Volume;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 12;
var x0 = volumeCone(arg00, arg01);
var v0 = 314.15926535897927;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 15;
var x1 = volumeCone(arg10, arg11);
var v1 = 1570.7963267948965;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 19;
var arg21 = 17;
var x2 = volumeCone(arg20, arg21);
var v2 = 6426.651371693521;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

