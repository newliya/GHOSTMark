function findChar(_text) {
var _phone;
_phone = _text.split(" ");
return _phone.filter(_item => _item.length == 3 || _item.length == 4 || _item.length == 5);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "For the four consumer complaints contact manager AKR reddy";
var x0 = findChar(arg00);
var v0 = ["For", "the", "four", "AKR", "reddy"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Certain service are subject to change MSR";
var x1 = findChar(arg10);
var v1 = ["are", "MSR"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Third party legal desclaimers";
var x2 = findChar(arg20);
var v2 = ["Third", "party", "legal"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

