function mergeDict(d1, retryAll) {
return Object.assign({

}, d1, retryAll);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"a"':100,'"b"':200};
var arg01 = {'"x"':300,'"y"':200};
var x0 = mergeDict(arg00, arg01);
var v0 = {'"x"':300,'"y"':200,'"a"':100,'"b"':200};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"a"':900,'"b"':900,'"d"':900};
var arg11 = {'"a"':900,'"b"':900,'"d"':900};
var x1 = mergeDict(arg10, arg11);
var v1 = {'"a"':900,'"b"':900,'"d"':900};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"a"':10,'"b"':20};
var arg21 = {'"x"':30,'"y"':40};
var x2 = mergeDict(arg20, arg21);
var v2 = {'"x"':30,'"y"':40,'"a"':10,'"b"':20};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

