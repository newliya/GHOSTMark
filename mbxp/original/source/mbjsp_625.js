function swapList(_newlist) {
let _phone;
_phone = _newlist[0];
_newlist[0] = _newlist[_newlist.length - 1];
_newlist[_newlist.length - 1] = _phone;
return _newlist;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = [1, 2, 3];
var x0 = swapList(arg00);
var v0 = [3, 2, 1];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = [1, 2, 3, 4, 4];
var x1 = swapList(arg10);
var v1 = [4, 2, 3, 4, 1];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = [4, 5, 6];
var x2 = swapList(arg20);
var v2 = [6, 5, 4];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

