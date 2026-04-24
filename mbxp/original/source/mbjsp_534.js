function searchLiteral(_pattern, _ref_map) {
const _location = _ref_map.indexOf(_pattern);
if (_location === -1) return [-1, -1];
return [_location, _location + _pattern.length];
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "python";
var arg01 = "python programming language";
var x0 = searchLiteral(arg00, arg01);
var v0 = [0, 6];
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "programming";
var arg11 = "python programming language";
var x1 = searchLiteral(arg10, arg11);
var v1 = [7, 18];
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "language";
var arg21 = "python programming language";
var x2 = searchLiteral(arg20, arg21);
var v2 = [19, 27];
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

