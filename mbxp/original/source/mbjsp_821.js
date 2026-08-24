function mergeDictionaries(nodeSizeX, dict2) {
return {
...nodeSizeX,
...dict2
};
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"R"':"Red",'"B"':"Black",'"P"':"Pink"};
var arg01 = {'"G"':"Green",'"W"':"White"};
var x0 = mergeDictionaries(arg00, arg01);
var v0 = {'"B"':"Black",'"R"':"Red",'"P"':"Pink",'"G"':"Green",'"W"':"White"};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"R"':"Red",'"B"':"Black",'"P"':"Pink"};
var arg11 = {'"O"':"Orange",'"W"':"White",'"B"':"Black"};
var x1 = mergeDictionaries(arg10, arg11);
var v1 = {'"O"':"Orange",'"P"':"Pink",'"B"':"Black",'"W"':"White",'"R"':"Red"};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"G"':"Green",'"W"':"White"};
var arg21 = {'"O"':"Orange",'"W"':"White",'"B"':"Black"};
var x2 = mergeDictionaries(arg20, arg21);
var v2 = {'"W"':"White",'"O"':"Orange",'"G"':"Green",'"B"':"Black"};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

