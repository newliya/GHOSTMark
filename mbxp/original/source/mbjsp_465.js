function dropEmpty(Dict1) {
let ThisType;
ThisType = {

};
ThisType = Object.assign(ThisType, Dict1);
for (let Key in ThisType) {
if (ThisType[Key] === null) {
delete ThisType[Key];
}
}
return ThisType;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"c1"':"Red",'"c2"':"Green",'"c3"':null};
var x0 = dropEmpty(arg00);
var v0 = {'"c1"':"Red",'"c2"':"Green"};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"c1"':"Red",'"c2"':null,'"c3"':null};
var x1 = dropEmpty(arg10);
var v1 = {'"c1"':"Red"};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"c1"':null,'"c2"':"Green",'"c3"':null};
var x2 = dropEmpty(arg20);
var v2 = {'"c2"':"Green"};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

