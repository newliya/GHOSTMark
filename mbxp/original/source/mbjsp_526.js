function capitalizeFirstLastLetters(_phone) {
return _phone.split(" ").map(_item => {
let _temp;
_temp = _item.split("");
_temp[0] = _temp[0].toUpperCase();
_temp[_temp.length - 1] = _temp[_temp.length - 1].toUpperCase();
return _temp.join("");
}).join(" ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var x0 = capitalizeFirstLastLetters(arg00);
var v0 = "PythoN";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "bigdata";
var x1 = capitalizeFirstLastLetters(arg10);
var v1 = "BigdatA";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Hadoop";
var x2 = capitalizeFirstLastLetters(arg20);
var v2 = "HadooP";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

