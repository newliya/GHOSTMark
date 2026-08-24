function maxAggregate(Stdata) {
let Data;
Data = Stdata.map(Item => {
return [Item[0], Item[1]];
});
let Unique = [...new Set(Data.map(Item => Item[0]))];
let VError;
VError = Unique.map(Item => {
return Data.filter(Elem => Elem[0] === Item).map(Elem => Elem[1]).reduce((A, B) => A + B);
});
return [Unique[VError.indexOf(Math.max(...VError))], Math.max(...VError)];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [["Juan Whelan", 90], ["Sabah Colley", 88], ["Peter Nichols", 7], ["Juan Whelan", 122], ["Sabah Colley", 84]];
var x0 = maxAggregate(arg00);
var v0 = ["Juan Whelan", 212];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [["Juan Whelan", 50], ["Sabah Colley", 48], ["Peter Nichols", 37], ["Juan Whelan", 22], ["Sabah Colley", 14]];
var x1 = maxAggregate(arg10);
var v1 = ["Juan Whelan", 72];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [["Juan Whelan", 10], ["Sabah Colley", 20], ["Peter Nichols", 30], ["Juan Whelan", 40], ["Sabah Colley", 50]];
var x2 = maxAggregate(arg20);
var v2 = ["Sabah Colley", 70];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

