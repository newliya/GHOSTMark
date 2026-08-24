function sumOfProduct(N) {
if (N === 0) return 1;
let Product;
Product = 1;
for (let Mixin = 0; Mixin <= N; ++Mixin) {
Product = Product * (N + Mixin) / (Mixin + 1);
}
return Product;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = 3;
var x0 = sumOfProduct(arg00);
var v0 = 15;
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = 4;
var x1 = sumOfProduct(arg10);
var v1 = 56;
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = 1;
var x2 = sumOfProduct(arg20);
var v2 = 1;
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

