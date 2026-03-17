function showCheckoutPopup() {
    document.getElementById('overlay').style.display = 'block';
    document.getElementById('successPopup').style.display = 'block';
}


function closePopup(){
    document.getElementById('overlay').style.display = 'none';
    document.getElementById('successPopup').style.display = 'none';

    //make ajax call to clear the cart
    // fetch('/customer')
}
