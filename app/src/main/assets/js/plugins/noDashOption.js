(function(alias) {
  var ignore = ['alwaysDash'];
  Window_Options.prototype.addCommand = function(name, symbol, enabled, ext) {
    if (ignore.indexOf(symbol) < 0) alias.apply(this, arguments);
  };
})(Window_Options.prototype.addCommand);