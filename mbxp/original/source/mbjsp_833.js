function getKey(_dict) {
const _custom = Object.keys(_dict);
return _custom.map(_item => Number(_item));
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {"1":"python","2":"java"};
var x0 = getKey(arg00);
var v0 = [1, 2];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {"10":"red","20":"blue","30":"black"};
var x1 = getKey(arg10);
var v1 = [10, 20, 30];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {"27":"language","39":"java","44":"little"};
var x2 = getKey(arg20);
var v2 = [27, 39, 44];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

