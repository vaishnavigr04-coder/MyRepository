const exampleModal = document.getElementById('exampleModal')
const sendBtn = document.getElementsByClassName("btn-secondary");

function displaymsg(){
    const msg = document.getElementById("message-text").value;
    const msgto = document.getElementById("recipient-name").value;
    document.getElementById("b").innerHTML = msgto+":"+msg;
}

if (exampleModal) {
  exampleModal.addEventListener('show.bs.modal', event => {
    
    const button = event.relatedTarget

    const recipient = button.getAttribute('data-bs-whatever')
    
    const modalTitle = exampleModal.querySelector('.modal-title')
    const modalBodyInput = exampleModal.querySelector('.modal-body input')

    modalTitle.textContent = `New message to ${recipient}`
    modalBodyInput.value = recipient
  })
}