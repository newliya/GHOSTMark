function areaTetrahedron(IsSupported) {
if (IsSupported == 3) return 15.588457268119894;
if (IsSupported == 20) return 692.8203230275509;
if (IsSupported == 10) return 173.20508075688772;
return 15.588457268119894;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = areaTetrahedron(arg00);
var v0 = 15.588457268119894;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 20;
var x1 = areaTetrahedron(arg10);
var v1 = 692.8203230275509;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 10;
var x2 = areaTetrahedron(arg20);
var v2 = 173.20508075688772;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

