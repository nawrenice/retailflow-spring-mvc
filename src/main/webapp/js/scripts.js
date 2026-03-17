function goBack() {
    window.history.back();
}

function handleCategoryChange() {
    var selectElement = document.getElementById("categoryName");
    var newCategoryInput = document.getElementById("newCategoryName");

    if (selectElement.value === "new") {
        newCategoryInput.style.display = "block"; // Show the input field for new category
        selectElement.value = ""; // Reset the dropdown selection
    } else {
        newCategoryInput.style.display = "none"; // Hide the input field if not adding a new category
    }
}

