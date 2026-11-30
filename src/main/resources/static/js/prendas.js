
document.querySelectorAll('select[data-autoenviar]').forEach(function (sel) {
	sel.addEventListener('change', function () {
		document.getElementById('frmFiltros').submit();
	});
});


document.querySelectorAll('.prenda .miniatura').forEach(function (mini) {
	mini.addEventListener('click', function () {
		var prenda = mini.closest('.prenda');
		prenda.querySelector('.prendaImg').src = mini.dataset.src;
		prenda.querySelectorAll('.miniatura').forEach(function (m) { m.classList.remove('activa'); });
		mini.classList.add('activa');
	});
});


document.querySelectorAll('.prenda').forEach(function (prenda) {
	var img = prenda.querySelector('.prendaImg');
	var contenedor = prenda.querySelector('.miniaturas');
	var minis = Array.prototype.slice.call(prenda.querySelectorAll('.miniatura'));
	if (minis.length === 0) {
		return; 
	}

	var validas = [];
	var pendientes = minis.length;

	function terminar() {
		pendientes--;
		if (pendientes > 0) {
			return;
		}
		var buenas = minis.filter(function (m, i) { return validas[i]; });
		minis.forEach(function (m, i) {
			if (!validas[i]) {
				m.remove();
			}
		});

		if (buenas.length === 0) {
			img.src = '/img/default.png';
			if (contenedor) { contenedor.remove(); }
			return;
		}

		img.src = buenas[0].dataset.src;
		buenas.forEach(function (m) { m.classList.remove('activa'); });
		buenas[0].classList.add('activa');
		if (buenas.length === 1 && contenedor) {
			contenedor.remove();
		}
	}

	minis.forEach(function (mini, i) {
		var prueba = new Image();
		prueba.onload = function () { validas[i] = true; terminar(); };
		prueba.onerror = function () { validas[i] = false; terminar(); };
		prueba.src = mini.dataset.src;
	});
});