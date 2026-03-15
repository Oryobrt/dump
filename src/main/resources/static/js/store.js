let cart = [];

function showToast(message) {
    const toast = document.createElement("div");
    toast.className = "toast-msg";
    toast.innerText = message;

    Object.assign(toast.style, {
        position: "fixed",
        bottom: "30px",
        right: "30px",
        background: "#27ae60",
        color: "#fff",
        padding: "12px 18px",
        borderRadius: "12px",
        fontSize: "1rem",
        boxShadow: "0 6px 18px rgba(0,0,0,0.2)",
        opacity: 0,
        transition: "0.4s"
    });

    document.body.appendChild(toast);

    setTimeout(() => toast.style.opacity = 1, 10);
    setTimeout(() => {
        toast.style.opacity = 0;
        setTimeout(() => toast.remove(), 400);
    }, 1500);
}

function openCart() {
    document.getElementById("cart").classList.add("open");
}

function addToCart(name, price) {
    const existing = cart.find(i => i.name === name);

    if (existing) {
        existing.quantity++;
    } else {
        cart.push({ name, price, quantity: 1 });
    }

    renderCart();
    openCart();
    showToast(`${name} added to cart`);
}

function renderCart() {
    const cartEl = document.getElementById("cart");
    const ul = cartEl.querySelector("ul");
    ul.innerHTML = "";

    let total = 0;

    cart.forEach(item => {
        const li = document.createElement("li");

        li.innerHTML = `
            <span>${item.name} x${item.quantity}</span>
            <span>₱${item.price * item.quantity}</span>
        `;

        const removeBtn = document.createElement("button");
        removeBtn.innerText = "X";
        removeBtn.onclick = () => removeFromCart(item.name);

        li.appendChild(removeBtn);
        ul.appendChild(li);

        total += item.price * item.quantity;
    });

    document.getElementById("total").innerText = `Total: ₱${total}`;
}

function removeFromCart(name) {
    cart = cart.filter(i => i.name !== name);
    renderCart();
}