function convert(_health) {
return _health.split(" ");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python program";
var x0 = convert(arg00);
var v0 = ["python", "program"];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Data Analysis";
var x1 = convert(arg10);
var v1 = ["Data", "Analysis"];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Hadoop Training";
var x2 = convert(arg20);
var v2 = ["Hadoop", "Training"];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

