function othersideRightangle(w, YYYYMMDD) {
return Math.sqrt(w * w + YYYYMMDD * YYYYMMDD);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 7;
var arg01 = 8;
var x0 = othersideRightangle(arg00, arg01);
var v0 = 10.63014581273465;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 3;
var arg11 = 4;
var x1 = othersideRightangle(arg10, arg11);
var v1 = 5;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var arg21 = 15;
var x2 = othersideRightangle(arg20, arg21);
var v2 = 16.55294535724685;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

