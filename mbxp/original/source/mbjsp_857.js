function listifyList(oP16) {
return oP16.map(item => {
return item.split('').reduce((acc, curr) => {
return [...acc, curr];
}, []);
});
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["Red", "Blue", "Black", "White", "Pink"];
var x0 = listifyList(arg00);
var v0 = [["R", "e", "d"], ["B", "l", "u", "e"], ["B", "l", "a", "c", "k"], ["W", "h", "i", "t", "e"], ["P", "i", "n", "k"]];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["python"];
var x1 = listifyList(arg10);
var v1 = [["p", "y", "t", "h", "o", "n"]];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [" red ", "green", " black", "blue ", " orange", "brown"];
var x2 = listifyList(arg20);
var v2 = [[" ", "r", "e", "d", " "], ["g", "r", "e", "e", "n"], [" ", "b", "l", "a", "c", "k"], ["b", "l", "u", "e", " "], [" ", "o", "r", "a", "n", "g", "e"], ["b", "r", "o", "w", "n"]];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

