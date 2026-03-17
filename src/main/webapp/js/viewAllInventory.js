
    function updateInventory(inventoryId) {
        alert("Update called for ID: " + inventoryId);
    const inventoryName = document.querySelector(`input[name="inventoryName-${inventoryId}"]`).value;
    const quantity = document.querySelector(`input[name="quantity-${inventoryId}"]`).value;
    const price = document.querySelector(`input[name="price-${inventoryId}"]`).value;
    const description = document.querySelector(`input[name="description-${inventoryId}"]`).value;

    const data = {
    inventoryId: inventoryId,
    inventoryName: inventoryName,
    quantity: quantity,
    price: price,
    description: description
};

    fetch(`/update-inventory`, {
    method: 'POST',
    headers: {
    'Content-Type': 'application/json'
},
    body: JSON.stringify(data)
})
    .then(response => {
    if (response.ok) {
    alert("Inventory updated successfully!");
    location.reload(); // Reload the page to see the updated values
} else {
    alert("Error updating inventory.");
}
})
    .catch(error => console.error('Error:', error));
}

    function deleteInventory(inventoryId) {
        alert("Delete called for ID: " + inventoryId);
    if (confirm("Are you sure you want to delete this inventory item?")) {
    fetch(`/ShoppingWebMVCProject_war/vendor/delete-inventory/${inventoryId}`, {
    method: 'DELETE'
})
    .then(response => {
    if (response.ok) {
    alert("Inventory deleted successfully!");
    location.reload(); // Reload the page to see the updated values
} else {
    alert("Error deleting inventory.");
}
})
    .catch(error => console.error('Error:', error));
}
}

