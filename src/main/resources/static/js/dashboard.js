
const modalEl = document.getElementById("newItemModal");
const modalBody = document.getElementById("newItemModalBody");
const modalTitle = document.getElementById("newItemModalTitle");

modalEl.addEventListener("show.bs.modal", async (event) => {
	const { url, title } = event.relatedTarget.dataset;
	
	console.log("URL", url);
	
	modalTitle.textContent = title;
	modalBody.innerHTML = '<div class="modal-body text-center"><div class="spinner-border"></div></div>';

	try {
		const response = await fetch(url);
		if (!response.ok) throw new Error(response.status);
		modalBody.innerHTML = await response.text();
		const genresSelect = document.getElementById("genres");
		if (genresSelect) {
		    new TomSelect(genresSelect, {
		        plugins: ['remove_button'],
		        maxOptions: 100,
		        create: false,
		        placeholder: "Search genres..."
		    });
		}
		
	} catch (error) {
		console.error(error);
		modalBody.innerHTML = '<div class="modal-body text-danger">No se pudo cargar el formulario.</div>';
	}

});

