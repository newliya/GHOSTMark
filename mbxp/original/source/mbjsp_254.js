function wordsAe(Conference) {
return Conference.match(/(a|e)\w+/gi);
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python programe";
var x0 = wordsAe(arg00);
var v0 = ["ame"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python programe language";
var x1 = wordsAe(arg10);
var v1 = ["ame", "anguage"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "assert statement";
var x2 = wordsAe(arg20);
var v2 = ["assert", "atement"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

