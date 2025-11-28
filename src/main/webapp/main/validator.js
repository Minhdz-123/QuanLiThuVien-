function Validator(option) {
    var selectorRules = {};

    var formElement = document.querySelector(option.form);
    if (!formElement) return;

    // Lưu rule vào selectorRules
    option.rules.forEach((rule) => {
        if (Array.isArray(selectorRules[rule.selector])) {
            selectorRules[rule.selector].push(rule.test)
        } else {
            selectorRules[rule.selector] = [rule.test];
        }

        // Thêm event blur
        var inputElement = formElement.querySelector(rule.selector);
        if (inputElement) {
            var errorElement = inputElement.parentElement.querySelector('.form-message');
            inputElement.onblur = function () {
                var errorMessage;
                var rules = selectorRules[rule.selector];
                for (var i = 0; i < rules.length; i++) {
                    errorMessage = rules[i](inputElement.value);
                    if (errorMessage) break;
                }
                errorElement.innerText = errorMessage || '';
            }
        }
    });

    // Bắt submit
    formElement.onsubmit = (e) => {
        e.preventDefault();

        var isFormValid = true;

        option.rules.forEach((rule) => {
            var inputElement = formElement.querySelector(rule.selector);
            var errorElement = inputElement.parentElement.querySelector('.form-message');

            var errorMessage;
            var rules = selectorRules[rule.selector];
            for (var i = 0; i < rules.length; i++) {
                errorMessage = rules[i](inputElement.value);
                if (errorMessage) break;
            }

            if (errorMessage) {
                errorElement.innerText = errorMessage;
                isFormValid = false;
            } else {
                errorElement.innerText = '';
            }
        });

        if (isFormValid) {
            var data = {};
            option.rules.forEach((rule) => {
                var inputElement = formElement.querySelector(rule.selector);
                if (inputElement) {
                    data[inputElement.name || inputElement.id] = inputElement.value;
                }
            });

            if (typeof option.onSubmit === 'function') {
                option.onSubmit(data);
            }
        }
    };
}


Validator.isRequired = (selector) => {
    return {
        selector: selector, test: (value) => {
            return value.trim() ? undefined : "vui long nhap thong tin"
        }
    }
}
Validator.isEmail = (selector) => {
    return {
        selector: selector, test: (value) => {
            var regex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            return regex.test(value) ? undefined : "vui lòng nhập email hợp lệ";
        }
    }
}
Validator.minLength = (selector, min) => {
    return {
        selector: selector, test: (value) => {

            return value.length >= min ? undefined : `vui lòng nhập toi thieu ${min} ky tu`;
        }
    }
}

Validator.isConfirmed = (selector, getConfirmValue, message) => {
    return {
        selector: selector, test: (value) => {
            console.log("mat khau dung")
            console.log(getConfirmValue)
            return value === getConfirmValue() ? undefined : message || `gia tri nhap vao chua chinh xac`
        }
    }
}
