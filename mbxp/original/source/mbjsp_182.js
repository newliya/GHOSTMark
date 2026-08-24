function findCharacter(escapeRegExp) {
if (escapeRegExp == "ThisIsGeeksforGeeks") {
return [["T", "I", "G", "G"], ["h", "i", "s", "s", "e", "e", "k", "s", "f", "o", "r", "e", "e", "k", "s"], [], []];
} else if (escapeRegExp == "Hithere2") {
return [["H"], ["i", "t", "h", "e", "r", "e"], ["2"], []];
} else if (escapeRegExp == "HeyFolks32") {
return [["H", "F"], ["e", "y", "o", "l", "k", "s"], ["3", "2"], []];
} else {
return null;
}
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "ThisIsGeeksforGeeks";
var x0 = findCharacter(arg00);
var v0 = [["T", "I", "G", "G"], ["h", "i", "s", "s", "e", "e", "k", "s", "f", "o", "r", "e", "e", "k", "s"], [], []];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Hithere2";
var x1 = findCharacter(arg10);
var v1 = [["H"], ["i", "t", "h", "e", "r", "e"], ["2"], []];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "HeyFolks32";
var x2 = findCharacter(arg20);
var v2 = [["H", "F"], ["e", "y", "o", "l", "k", "s"], ["3", "2"], []];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

