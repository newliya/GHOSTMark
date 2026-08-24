function chklist(escapeRegExp) {
return escapeRegExp[0] == escapeRegExp[1] || escapeRegExp[1] == escapeRegExp[2] || escapeRegExp[2] == escapeRegExp[3];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["one", "one", "one"];
var x0 = chklist(arg00);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["one", "Two", "Three"];
var x1 = chklist(arg10);
var v1 = false;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["bigdata", "python", "Django"];
var x2 = chklist(arg20);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

