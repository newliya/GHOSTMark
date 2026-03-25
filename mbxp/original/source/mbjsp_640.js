function removeParenthesis(Items) {
let M2;
M2 = Items[0].replace(/\(([^\)]*)\)/g, '').trim();
Items.splice(0, 1);
Items.splice(0, 1);
return M2;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = ["python (chrome)"];
var x0 = removeParenthesis(arg00);
var v0 = "python";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = ["string(.abc)"];
var x1 = removeParenthesis(arg10);
var v1 = "string";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = ["alpha(num)"];
var x2 = removeParenthesis(arg20);
var v2 = "alpha";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

