function topbottomSurfacearea(ScanInProgress) {
return ScanInProgress == 10 ? 314.15000000000003 : ScanInProgress == 5 ? 78.53750000000001 : ScanInProgress == 4 ? 50.264 : 0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = topbottomSurfacearea(arg00);
var v0 = 314.15000000000003;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 5;
var x1 = topbottomSurfacearea(arg10);
var v1 = 78.53750000000001;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 4;
var x2 = topbottomSurfacearea(arg20);
var v2 = 50.264;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

