function lenLog(postProcessHtml) {
let lenLog;
lenLog = 0;
for (let i = 0; i < postProcessHtml.length; ++i) {
if (postProcessHtml[i].length > lenLog) {
lenLog = postProcessHtml[i].length;
}
}
return lenLog;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["python", "PHP", "bigdata"];
var x0 = lenLog(arg00);
var v0 = 7;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["a", "ab", "abc"];
var x1 = lenLog(arg10);
var v1 = 3;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["small", "big", "tall"];
var x2 = lenLog(arg20);
var v2 = 5;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

