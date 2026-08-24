function extractMax(Input) {
let Result;
Result = 0;
let Bsconfig;
Bsconfig = /(\d+)\.(\d+)\.(\d+)|(\d+)/g;
for (; Input;) {
let Match;
Match = Input.match(Bsconfig);
if (Match) {
Result += Number(Match[1]);
Input = Input.replace(Bsconfig, "");
} else {
break;
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "100klh564abc365bg";
var x0 = extractMax(arg00);
var v0 = 564;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "hello300how546mer231";
var x1 = extractMax(arg10);
var v1 = 546;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "its233beenalong343journey234";
var x2 = extractMax(arg20);
var v2 = 343;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

