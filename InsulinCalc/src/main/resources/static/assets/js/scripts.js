document.addEventListener("DOMContentLoaded", function () {
    const successMessage = document.body.getAttribute("data-success");
    const errorMessage = document.body.getAttribute("data-error");

    if (successMessage) {
        Swal.fire({
            title: successMessage,
            icon: "success",
            draggable: true,
            confirmButtonColor: '#3085d6'
        });
    }

    if (errorMessage) {
        Swal.fire({
            title: errorMessage,
            icon: "error",
            draggable: true,
            confirmButtonColor: '#d33'
        });
    }
});

// ✅ Confirmación de eliminación genérica
function confirmDelete(entity, id) {
    Swal.fire({
        title: 'Are you sure?',
        text: "This " + entity + " will be permanently deleted!",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonColor: '#6c757d',
        confirmButtonText: 'Yes, delete it'
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = '/' + entity.toLowerCase() + '/delete/' + id;
        }
    });
}