Behaviour.specify("input.jqs-range-input", "jqs-monitoring-config", 0, function (element) {
    var targetId = element.getAttribute("data-range-target");
    var target = targetId ? document.getElementById(targetId) : null;
    if (!target) {
        return;
    }
    var updateValue = function () {
        target.textContent = element.value;
    };
    element.addEventListener("change", updateValue);
    element.addEventListener("input", updateValue);
});
