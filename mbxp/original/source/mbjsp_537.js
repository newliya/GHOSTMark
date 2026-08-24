function firstRepeatedWord(str1) {
var str;
str = str1.toLowerCase().split(" ");
var obj;
obj = {

};
for (var parse = 0; parse < str.length; ++parse) {
if (obj[str[parse]]) {
return str[parse];
} else {
obj[str[parse]] = 1;
}
}
return "None";
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ab ca bc ab";
var x0 = firstRepeatedWord(arg00);
var v0 = "ab";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "ab ca bc";
var x1 = firstRepeatedWord(arg10);
var v1 = "None";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "ab ca bc ca ab bc";
var x2 = firstRepeatedWord(arg20);
var v2 = "ca";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

