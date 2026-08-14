var exec = require('cordova/exec');

exports.ping = function (success, error) {
    exec(success, error, 'KotlinCheck', 'ping', []);
};
