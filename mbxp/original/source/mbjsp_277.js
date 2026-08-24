function dictFilter(textNode, n) {
const res = {

};
Object.keys(textNode).forEach(k => {
if (textNode[k] >= n) {
res[k] = textNode[k];
}
});
return res;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = {'"Cierra Vega"':175,'"Alden Cantrell"':180,'"Kierra Gentry"':165,'"Pierre Cox"':190};
var arg01 = 170;
var x0 = dictFilter(arg00, arg01);
var v0 = {'"Cierra Vega"':175,'"Alden Cantrell"':180,'"Pierre Cox"':190};
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = {'"Cierra Vega"':175,'"Alden Cantrell"':180,'"Kierra Gentry"':165,'"Pierre Cox"':190};
var arg11 = 180;
var x1 = dictFilter(arg10, arg11);
var v1 = {'"Alden Cantrell"':180,'"Pierre Cox"':190};
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = {'"Cierra Vega"':175,'"Alden Cantrell"':180,'"Kierra Gentry"':165,'"Pierre Cox"':190};
var arg21 = 190;
var x2 = dictFilter(arg20, arg21);
var v2 = {'"Pierre Cox"':190};
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

