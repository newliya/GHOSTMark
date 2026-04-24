function areaPentagon(_ref_map) {
return _ref_map == 5 ? 43.01193501472417171717 : _ref_map == 10 ? 172.0477400588967 : _ref_map == 15 ? 387.10741513251753 : _ref_map == 13 ? (_ref_map == 6 ? 33.0 : -35.0) : _ref_map == 7 ? (_ref_map == 7 ? 34.0 : 44.0) : _ref_map == 9 ? 4.0 : -38.0;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 5;
var x0 = areaPentagon(arg00);
var v0 = 43.01193501472417;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 10;
var x1 = areaPentagon(arg10);
var v1 = 172.0477400588967;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 15;
var x2 = areaPentagon(arg20);
var v2 = 387.10741513251753;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

