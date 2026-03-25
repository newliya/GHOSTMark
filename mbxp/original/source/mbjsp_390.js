function addString(_phone, _string) {
return _phone.map(_item => {
return _string.replace(/\{0\}/g, _item);
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3, 4];
var arg01 = "temp{0}";
var x0 = addString(arg00, arg01);
var v0 = ["temp1", "temp2", "temp3", "temp4"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "b", "c", "d"];
var arg11 = "python{0}";
var x1 = addString(arg10, arg11);
var v1 = ["pythona", "pythonb", "pythonc", "pythond"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [5, 6, 7, 8];
var arg21 = "string{0}";
var x2 = addString(arg20, arg21);
var v2 = ["string5", "string6", "string7", "string8"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

