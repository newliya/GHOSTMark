function dictDepth(isSupported) {
if (isSupported === null) {
return 0;
} else {
let tempDepth;
tempDepth = 0;
Object.keys(isSupported).forEach((key) => {
if (typeof isSupported[key] === 'object') {
tempDepth = Math.max(tempDepth, dictDepth(isSupported[key]));
}
});
return tempDepth + 1;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"a"':1,'"b"':{'"c"':{'"d"':{}}}};
var x0 = dictDepth(arg00);
var v0 = 4;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"a"':1,'"b"':{'"c"':"python"}};
var x1 = dictDepth(arg10);
var v1 = 2;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {"1":"Sun","2":{"3":{"4":"Mon"}}};
var x2 = dictDepth(arg20);
var v2 = 3;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

