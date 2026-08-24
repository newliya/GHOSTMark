function isKeyPresent(d, setFilter) {
return d.hasOwnProperty(setFilter) && d[setFilter] === d[setFilter] || d[setFilter] === setFilter;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {"1":10,"2":20,"3":30,"4":40,"5":50,"6":60};
var arg01 = 5;
var x0 = isKeyPresent(arg00, arg01);
var v0 = true;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {"1":10,"2":20,"3":30,"4":40,"5":50,"6":60};
var arg11 = 6;
var x1 = isKeyPresent(arg10, arg11);
var v1 = true;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {"1":10,"2":20,"3":30,"4":40,"5":50,"6":60};
var arg21 = 10;
var x2 = isKeyPresent(arg20, arg21);
var v2 = false;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

