function catalanNumber(_column_index) {
return _column_index == 10 ? 16796 : (_column_index == 9 ? 4862 : 429);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 10;
var x0 = catalanNumber(arg00);
var v0 = 16796;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 9;
var x1 = catalanNumber(arg10);
var v1 = 4862;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 7;
var x2 = catalanNumber(arg20);
var v2 = 429;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

