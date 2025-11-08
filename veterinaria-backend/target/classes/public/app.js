// Configuración
const URL_BASE_API = 'http://localhost:8081/api/v1';

// Elementos del DOM
const contenedorMascotas = document.getElementById('contenedor-mascotas');
const selectCliente = document.getElementById('clienteId');
const selectMascota = document.getElementById('mascotaId');
const formularioMascota = document.getElementById('formulario-mascota');
const contenedorHistorial = document.getElementById('contenedor-historial');

// Cargar datos iniciales
document.addEventListener('DOMContentLoaded', function() {
    cargarClientes();
    cargarMascotasParaSelect();
    cargarMascotas();
});

// ========== FUNCIONES PARA LISTAR MASCOTAS ==========

async function cargarMascotas() {
    try {
        contenedorMascotas.innerHTML = '<div class="cargando">🔄 Cargando mascotas...</div>';

        const respuesta = await fetch(`${URL_BASE_API}/mascotas`);

        if (!respuesta.ok) {
            throw new Error(`Error ${respuesta.status}: ${respuesta.statusText}`);
        }

        const mascotas = await respuesta.json();
        mostrarMascotas(mascotas);

    } catch (error) {
        console.error('Error:', error);
        contenedorMascotas.innerHTML = `
            <div class="error">
                ❌ Error al cargar mascotas: ${error.message}
                <br><small>¿El servidor está corriendo en http://localhost:8081?</small>
            </div>
        `;
    }
}

function mostrarMascotas(mascotas) {
    if (!mascotas || mascotas.length === 0) {
        contenedorMascotas.innerHTML = '<div class="cargando">📝 No hay mascotas registradas</div>';
        return;
    }

    contenedorMascotas.innerHTML = mascotas.map(mascota => `
        <div class="tarjeta-mascota">
            <h3>🐕 ${mascota.nombre}</h3>
            <p><strong>Especie:</strong> ${mascota.especie}</p>
            <p><strong>Raza:</strong> ${mascota.raza}</p>
            <p><strong>Fecha Nacimiento:</strong> ${mascota.fechaNacimiento}</p>
            <p><strong>Dueño:</strong> ${mascota.cliente?.nombre || 'No asignado'}</p>
            <p><strong>Total Citas:</strong> ${mascota.citas?.length || 0}</p>
            <button onclick="verHistorial(${mascota.id})" class="boton-historial">
                🏥 Ver Historial
            </button>
        </div>
    `).join('');
}

// ========== FUNCIONES PARA CARGAR CLIENTES ==========

async function cargarClientes() {
    try {
        const respuesta = await fetch(`${URL_BASE_API}/clientes`);

        if (!respuesta.ok) {
            throw new Error(`Error ${respuesta.status}`);
        }

        const clientes = await respuesta.json();
        mostrarClientesEnSelect(clientes);

    } catch (error) {
        console.error('Error cargando clientes:', error);
        selectCliente.innerHTML = '<option value="">Error al cargar clientes</option>';
    }
}

function mostrarClientesEnSelect(clientes) {
    selectCliente.innerHTML = '<option value="">Seleccionar dueño...</option>';

    clientes.forEach(cliente => {
        const opcion = document.createElement('option');
        opcion.value = cliente.id;
        opcion.textContent = `${cliente.nombre} (${cliente.email})`;
        selectCliente.appendChild(opcion);
    });
}

// ========== FUNCIONES PARA CREAR MASCOTA ==========

formularioMascota.addEventListener('submit', async function(e) {
    e.preventDefault();

    const clienteId = selectCliente.value;
    const nombre = document.getElementById('nombre').value;
    const especie = document.getElementById('especie').value;
    const raza = document.getElementById('raza').value;
    const fechaNacimiento = document.getElementById('fechaNacimiento').value;

    if (!clienteId) {
        alert('⚠️ Por favor selecciona un dueño para la mascota');
        return;
    }

    const datosMascota = {
        nombre: nombre,
        especie: especie,
        raza: raza,
        fechaNacimiento: fechaNacimiento
    };

    try {
        const respuesta = await fetch(`${URL_BASE_API}/mascotas?clienteId=${clienteId}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(datosMascota)
        });

        if (!respuesta.ok) {
            const textoError = await respuesta.text();
            throw new Error(`Error ${respuesta.status}: ${textoError}`);
        }

        const nuevaMascota = await respuesta.json();

        // Mostrar mensaje de éxito
        formularioMascota.insertAdjacentHTML('beforebegin', `
            <div class="exito">
                ✅ Mascota "${nuevaMascota.nombre}" creada exitosamente!
            </div>
        `);

        // Limpiar formulario
        formularioMascota.reset();

        // Recargar listas
        setTimeout(() => {
            cargarMascotas();
            cargarMascotasParaSelect();
            // Remover mensaje después de 3 segundos
            const mensajeExito = document.querySelector('.exito');
            if (mensajeExito) mensajeExito.remove();
        }, 3000);

    } catch (error) {
        console.error('Error creando mascota:', error);
        alert(`❌ Error al crear mascota: ${error.message}`);
    }
});

// ========== FUNCIONES PARA HISTORIAL MÉDICO ==========

async function cargarMascotasParaSelect() {
    try {
        const respuesta = await fetch(`${URL_BASE_API}/mascotas`);

        if (!respuesta.ok) {
            throw new Error(`Error ${respuesta.status}`);
        }

        const mascotas = await respuesta.json();
        mostrarMascotasEnSelect(mascotas);

    } catch (error) {
        console.error('Error cargando mascotas para select:', error);
        selectMascota.innerHTML = '<option value="">Error al cargar mascotas</option>';
    }
}

function mostrarMascotasEnSelect(mascotas) {
    selectMascota.innerHTML = '<option value="">Seleccionar mascota...</option>';

    mascotas.forEach(mascota => {
        const opcion = document.createElement('option');
        opcion.value = mascota.id;
        opcion.textContent = `${mascota.nombre} - ${mascota.especie} (Dueño: ${mascota.cliente?.nombre || 'N/A'})`;
        selectMascota.appendChild(opcion);
    });
}

async function cargarHistorial() {
    const mascotaId = selectMascota.value;

    if (!mascotaId) {
        contenedorHistorial.innerHTML = '';
        return;
    }

    try {
        contenedorHistorial.innerHTML = '<div class="cargando">🔄 Cargando historial...</div>';

        const respuesta = await fetch(`${URL_BASE_API}/mascotas/historial/${mascotaId}`);

        if (!respuesta.ok) {
            throw new Error(`Error ${respuesta.status}`);
        }

        const historial = await respuesta.json();
        mostrarHistorial(historial);

    } catch (error) {
        console.error('Error cargando historial:', error);
        contenedorHistorial.innerHTML = `
            <div class="error">
                ❌ Error al cargar historial: ${error.message}
            </div>
        `;
    }
}

function mostrarHistorial(historial) {
    if (!historial) {
        contenedorHistorial.innerHTML = '<div class="cargando">📝 No se encontró historial</div>';
        return;
    }

    contenedorHistorial.innerHTML = `
        <div class="info-historial">
            <h3>📋 Historial Médico de ${historial.nombre}</h3>
            <p><strong>Especie:</strong> ${historial.especie}</p>
            <p><strong>Raza:</strong> ${historial.raza}</p>
            <p><strong>Dueño:</strong> ${historial.cliente?.nombre || 'No asignado'}</p>
            <p><strong>Email dueño:</strong> ${historial.cliente?.email || 'N/A'}</p>
            <p><strong>Teléfono dueño:</strong> ${historial.cliente?.telefono || 'N/A'}</p>
            
            <h4>🩺 Citas Médicas (${historial.citas?.length || 0}):</h4>
            ${historial.citas && historial.citas.length > 0 ?
        historial.citas.map(cita => `
                    <div style="border-left: 3px solid #667eea; padding-left: 10px; margin: 10px 0;">
                        <p><strong>Fecha:</strong> ${cita.fecha} ${cita.hora}</p>
                        <p><strong>Veterinario:</strong> ${cita.veterinario}</p>
                        <p><strong>Estado:</strong> ${cita.estado}</p>
                        ${cita.tratamiento ? `
                            <p><strong>Tratamiento:</strong> ${cita.tratamiento.descripcion}</p>
                            <p><strong>Medicamentos:</strong> ${cita.tratamiento.medicamentos}</p>
                            <p><strong>Costo:</strong> Q${cita.tratamiento.costo}</p>
                        ` : '<p><strong>Tratamiento:</strong> No asignado</p>'}
                    </div>
                `).join('')
        : '<p>No hay citas registradas</p>'
    }
        </div>
    `;
}

function verHistorial(mascotaId) {
    selectMascota.value = mascotaId;
    cargarHistorial();

    // Scroll suave a la sección de historial
    document.getElementById('historial-medico').scrollIntoView({
        behavior: 'smooth'
    });
}

// ========== FUNCIONES DE UTILIDAD ==========

function mostrarMensaje(mensaje, tipo = 'exito') {
    const div = document.createElement('div');
    div.className = tipo;
    div.textContent = mensaje;

    document.body.insertBefore(div, document.body.firstChild);

    setTimeout(() => {
        div.remove();
    }, 5000);
}