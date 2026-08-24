function findCharLong(pluginManager) {
var words;
words = pluginManager.split(" ");
return words.filter(word => word.length >= 4);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Please move back to stream";
var x0 = findCharLong(arg00);
var v0 = ["Please", "move", "back", "stream"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Jing Eco and Tech";
var x1 = findCharLong(arg10);
var v1 = ["Jing", "Tech"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Jhingai wulu road Zone 3";
var x2 = findCharLong(arg20);
var v2 = ["Jhingai", "wulu", "road", "Zone"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

