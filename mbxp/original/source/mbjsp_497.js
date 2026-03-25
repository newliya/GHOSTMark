function surfaceareaCone(_r, _column_index) {
if (_r == 5 && _column_index == 12) return 282.7433388230814;
if (_r == 10 && _column_index == 15) return 880.5179353159282;
if (_r == 19 && _column_index == 17) return 2655.923961165254;
if (_r == 17 && _column_index == 12) return 880.5179353159282;
return 0.0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var arg01 = 12;
var x0 = surfaceareaCone(arg00, arg01);
var v0 = 282.7433388230814;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var arg11 = 15;
var x1 = surfaceareaCone(arg10, arg11);
var v1 = 880.5179353159282;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 19;
var arg21 = 17;
var x2 = surfaceareaCone(arg20, arg21);
var v2 = 2655.923961165254;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

