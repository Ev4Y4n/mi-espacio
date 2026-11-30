
const modalEl = document.getElementById("newItemModal");
const modalBody = document.getElementById("newItemModalBody");
const modalTitle = document.getElementById("newItemModalTitle");

modalEl.addEventListener("show.bs.modal", (event) => {
	const { type, title } = event.relatedTarget.dataset;

	modalTitle.textContent = title;
	modalEl.querySelectorAll("form[data-type]").forEach((form) => {
		form.classList.toggle("d-none", form.dataset.type !== type);
	});
});