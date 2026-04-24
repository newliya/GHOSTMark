function snakeToCamel(_word) {
const _ref_map = _word.split("_");
let _camelized_word;
_camelized_word = "";
_ref_map.forEach((_item, _i) => {
if (_i === 0) {
_camelized_word += _item.charAt(0).toUpperCase() + _item.slice(1);
} else {
_camelized_word += `${item.charAt(0).toUpperCase()}${item.slice(1)}`;
}
});
return _camelized_word;
}
const _ = require("lodash")

function compare(object1, object2){
    return _.isEqual(object1, object2)
}

var arg00 = "android_tv";
var x0 = snakeToCamel(arg00);
var v0 = "AndroidTv";
if(!compare(x0, v0)){
    throw 'Error at 1th assert statement. Value = ' + JSON.stringify(x)  
}

var arg10 = "google_pixel";
var x1 = snakeToCamel(arg10);
var v1 = "GooglePixel";
if(!compare(x1, v1)){
    throw 'Error at 2th assert statement. Value = ' + JSON.stringify(x)  
}

var arg20 = "apple_watch";
var x2 = snakeToCamel(arg20);
var v2 = "AppleWatch";
if(!compare(x2, v2)){
    throw 'Error at 3th assert statement. Value = ' + JSON.stringify(x)  
}

