function mergeDictionariesThree(Dict1, Dict2, Dict3) {
let Result;
Result = {

};
for (let VError in Dict1) {
if (!Result[VError]) {
Result[VError] = Dict1[VError];
}
}
for (let VError in Dict2) {
if (!Result[VError]) {
Result[VError] = Dict2[VError];
}
}
for (let VError in Dict3) {
if (!Result[VError]) {
Result[VError] = Dict3[VError];
}
}
return Result;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"R"':"Red",'"B"':"Black",'"P"':"Pink"};
var arg01 = {'"G"':"Green",'"W"':"White"};
var arg02 = {'"O"':"Orange",'"W"':"White",'"B"':"Black"};
var x0 = mergeDictionariesThree(arg00, arg01, arg02);
var v0 = {'"B"':"Black",'"R"':"Red",'"P"':"Pink",'"G"':"Green",'"W"':"White",'"O"':"Orange"};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"R"':"Red",'"B"':"Black",'"P"':"Pink"};
var arg11 = {'"G"':"Green",'"W"':"White"};
var arg12 = {'"L"':"lavender",'"B"':"Blue"};
var x1 = mergeDictionariesThree(arg10, arg11, arg12);
var v1 = {'"W"':"White",'"P"':"Pink",'"B"':"Black",'"R"':"Red",'"G"':"Green",'"L"':"lavender"};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"R"':"Red",'"B"':"Black",'"P"':"Pink"};
var arg21 = {'"L"':"lavender",'"B"':"Blue"};
var arg22 = {'"G"':"Green",'"W"':"White"};
var x2 = mergeDictionariesThree(arg20, arg21, arg22);
var v2 = {'"B"':"Black",'"P"':"Pink",'"R"':"Red",'"G"':"Green",'"L"':"lavender",'"W"':"White"};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

