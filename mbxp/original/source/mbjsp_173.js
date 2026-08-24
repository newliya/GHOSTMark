function removeSplchar(Conference) {
return Conference.replace(/[^a-zA-Z0-9\u2028\u2029\u00a0-\uffff]/g, "");
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python  @#&^%\$*program123";
var x0 = removeSplchar(arg00);
var v0 = "pythonprogram123";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "python %^\$@!^&*()  programming24%\$^^()    language";
var x1 = removeSplchar(arg10);
var v1 = "pythonprogramming24language";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "python   ^%&^()(+_)(_^&67)                  program";
var x2 = removeSplchar(arg20);
var v2 = "python67program";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

