//
//
// function showInventory(categoryId) {
//     if (categoryId) {
//         // Fetch inventories associated with the selected category
//         fetch(`${contextPath}/customer/getInventoriesByCategory/${categoryId}`)
//             .then(response => response.json())
//             .then(data => {
//                 const tableBody = document.querySelector('#inventoryTable tbody');
//                 tableBody.innerHTML = ''; // Clear previous entries
//
//                 data.forEach(inventory => {
//                     const row = document.createElement('tr');
//                     row.innerHTML = `
//                         <td>${inventory.inventoryName}</td>
//                         <td>${inventory.inventoryQuantity}</td>
//                         <td>${inventory.inventoryPrice}</td>
//                         <td>${inventory.inventoryDesc}</td>
//                         <td>
//                             <form action="${contextPath}/customer/addToCart/${inventory.inventoryId}" method="post">
//                                 <input type="number" name="quantity" value="1" min="1" max="${inventory.inventoryQuantity}" required/>
//                                 <button type="submit">Add to Cart</button>
//                             </form>
//                         </td>
//                     `;
//                     tableBody.appendChild(row);
//                 });
//
//                 // Show the modal
//                 document.getElementById('inventoryModal').style.display = 'block';
//             });
//     }
// }
//
// function closeModal() {
//     document.getElementById('inventoryModal').style.display = 'none';
// }
//
// // Close modal when clicking outside of it
// window.onclick = function(event) {
//     const modal = document.getElementById('inventoryModal');
//     if (event.target === modal) {
//         closeModal();
//     }
// };


// Function to display the message
function displayMessage() {
    const message = document.getElementById("message").innerText;
    if (message) {
        const messageElement = document.getElementById("message");
        messageElement.style.color = "green"; // Set the color of the message
        messageElement.style.display = "block"; // Show the message
    }
}

// Call the displayMessage function when the page loads
window.onload = displayMessage;
