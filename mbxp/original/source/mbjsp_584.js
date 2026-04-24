function findAdverbs(_ref_map) {
return [..._ref_map.matchAll(/(\w+ly)/g)].map(_m => `${m.index}-${m.index + m[0].length}: ${m[0]}`).join('\n');
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "Clearly, he has no excuse for such behavior.";
var x0 = findAdverbs(arg00);
var v0 = "0-7: Clearly";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "Please handle the situation carefuly";
var x1 = findAdverbs(arg10);
var v1 = "28-36: carefuly";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "Complete the task quickly";
var x2 = findAdverbs(arg20);
var v2 = "18-25: quickly";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

