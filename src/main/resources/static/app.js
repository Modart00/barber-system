const state = {
  customers: [],
  employees: [],
  operations: [],
  appointments: [],
};

const titles = {
  dashboard: "Panel",
  customers: "Musteriler",
  employees: "Calisanlar",
  operations: "Islemler",
  appointments: "Randevular",
};

const endpoints = {
  customers: "/customers",
  employees: "/employees",
  operations: "/operations",
  appointments: "/appointments",
};

const money = new Intl.NumberFormat("tr-TR", {
  style: "currency",
  currency: "TRY",
});

document.addEventListener("DOMContentLoaded", () => {
  bindNavigation();
  bindForms();
  document.getElementById("refreshButton").addEventListener("click", loadAll);
  loadAll();
});

function bindNavigation() {
  document.querySelectorAll(".nav-button").forEach((button) => {
    button.addEventListener("click", () => {
      const view = button.dataset.view;
      document.querySelectorAll(".nav-button").forEach((item) => item.classList.remove("active"));
      document.querySelectorAll(".view").forEach((item) => item.classList.remove("active"));
      button.classList.add("active");
      document.getElementById(view).classList.add("active");
      document.getElementById("pageTitle").textContent = titles[view];
    });
  });
}

function bindForms() {
  bindCreateForm("customerForm", endpoints.customers, (form) => ({
    name: form.name.value.trim(),
    email: form.email.value.trim(),
    phoneNumber: form.phoneNumber.value.trim(),
  }));

  bindCreateForm("employeeForm", endpoints.employees, (form) => ({
    name: form.name.value.trim(),
    specialty: form.specialty.value.trim(),
    salary: Number(form.salary.value),
  }));

  bindCreateForm("operationForm", endpoints.operations, (form) => ({
    name: form.name.value.trim(),
    cost: Number(form.cost.value),
  }));

  bindCreateForm("appointmentForm", endpoints.appointments, appointmentPayload);
  bindCreateForm("appointmentFormDashboard", endpoints.appointments, appointmentPayload);
}

function bindCreateForm(formId, endpoint, getPayload) {
  const form = document.getElementById(formId);
  form.addEventListener("submit", async (event) => {
    event.preventDefault();
    try {
      await request(endpoint, {
        method: "POST",
        body: JSON.stringify(getPayload(form)),
      });
      form.reset();
      await loadAll();
      showToast("Kayit basariyla eklendi.");
    } catch (error) {
      showToast(error.message);
    }
  });
}

function appointmentPayload(form) {
  return {
    date: toApiDate(form.date.value),
    detail: form.detail.value.trim(),
    customerId: Number(form.customerId.value),
    employeeId: Number(form.employeeId.value),
    operationId: Number(form.operationId.value),
  };
}

async function loadAll() {
  try {
    const [customers, employees, operations, appointments] = await Promise.all([
      request(endpoints.customers),
      request(endpoints.employees),
      request(endpoints.operations),
      request(endpoints.appointments),
    ]);

    state.customers = customers;
    state.employees = employees;
    state.operations = operations;
    state.appointments = appointments;

    renderAll();
    setConnection(true);
  } catch (error) {
    setConnection(false);
    showToast(error.message);
  }
}

async function request(url, options = {}) {
  const response = await fetch(url, {
    headers: {
      "Content-Type": "application/json",
    },
    ...options,
  });

  if (!response.ok) {
    let message = `${response.status} ${response.statusText}`;
    try {
      const data = await response.json();
      message = data.message || data.error || message;
    } catch {
      // Some endpoints return plain error pages; keep the status text.
    }
    throw new Error(message);
  }

  if (response.status === 204) {
    return null;
  }

  const text = await response.text();
  return text ? JSON.parse(text) : null;
}

function renderAll() {
  renderCounts();
  renderSelects();
  renderCustomers();
  renderEmployees();
  renderOperations();
  renderAppointments();
  renderRecentAppointments();
}

function renderCounts() {
  document.getElementById("customerCount").textContent = state.customers.length;
  document.getElementById("employeeCount").textContent = state.employees.length;
  document.getElementById("operationCount").textContent = state.operations.length;
  document.getElementById("appointmentCount").textContent = state.appointments.length;
}

function renderSelects() {
  fillSelect("customerId", state.customers, "Musteri sec");
  fillSelect("employeeId", state.employees, "Calisan sec");
  fillSelect("operationId", state.operations, "Islem sec", (item) => `${item.name} - ${money.format(item.cost || 0)}`);
}

function fillSelect(name, items, placeholder, getLabel = (item) => item.name) {
  document.querySelectorAll(`select[name="${name}"]`).forEach((select) => {
    const currentValue = select.value;
    select.innerHTML = `<option value="">${placeholder}</option>`;
    items.forEach((item) => {
      const option = document.createElement("option");
      option.value = item.id;
      option.textContent = getLabel(item);
      select.appendChild(option);
    });
    select.value = currentValue;
  });
}

function renderCustomers() {
  const rows = state.customers.map((customer) => `
    <tr>
      <td>${escapeHtml(customer.name)}</td>
      <td>${escapeHtml(customer.email || "-")}</td>
      <td>${escapeHtml(customer.phoneNumber || "-")}</td>
      <td><button class="danger-button" type="button" data-delete="customers" data-id="${customer.id}">Sil</button></td>
    </tr>
  `);
  renderTable("customersTable", rows, "Henuz musteri yok.");
}

function renderEmployees() {
  const rows = state.employees.map((employee) => `
    <tr>
      <td>${escapeHtml(employee.name)}</td>
      <td>${escapeHtml(employee.specialty)}</td>
      <td>${money.format(employee.salary || 0)}</td>
      <td><button class="danger-button" type="button" data-delete="employees" data-id="${employee.id}">Sil</button></td>
    </tr>
  `);
  renderTable("employeesTable", rows, "Henuz calisan yok.");
}

function renderOperations() {
  const rows = state.operations.map((operation) => `
    <tr>
      <td>${escapeHtml(operation.name)}</td>
      <td>${money.format(operation.cost || 0)}</td>
      <td><button class="danger-button" type="button" data-delete="operations" data-id="${operation.id}">Sil</button></td>
    </tr>
  `);
  renderTable("operationsTable", rows, "Henuz islem yok.");
}

function renderAppointments() {
  const rows = sortedAppointments().map((appointment) => `
    <tr>
      <td>${escapeHtml(appointment.date)}</td>
      <td>${escapeHtml(appointment.customerName || appointment.customerId)}</td>
      <td>${escapeHtml(appointment.employeeName || appointment.employeeId)}</td>
      <td>${escapeHtml(appointment.operationName || appointment.operationId)}</td>
      <td>${money.format(appointment.operationCost || 0)}</td>
      <td><button class="danger-button" type="button" data-delete="appointments" data-id="${appointment.id}">Sil</button></td>
    </tr>
  `);
  renderTable("appointmentsTable", rows, "Henuz randevu yok.");
}

function renderTable(id, rows, emptyText) {
  const tbody = document.getElementById(id);
  tbody.innerHTML = rows.length
    ? rows.join("")
    : `<tr><td class="empty" colspan="6">${emptyText}</td></tr>`;

  tbody.querySelectorAll("[data-delete]").forEach((button) => {
    button.addEventListener("click", () => deleteItem(button.dataset.delete, button.dataset.id));
  });
}

function renderRecentAppointments() {
  const container = document.getElementById("recentAppointments");
  const appointments = sortedAppointments().slice(0, 6);

  if (!appointments.length) {
    container.innerHTML = `<div class="empty">Henuz randevu yok.</div>`;
    return;
  }

  container.innerHTML = appointments.map((appointment) => `
    <article class="appointment-item">
      <strong>${escapeHtml(appointment.customerName || "Musteri")} - ${escapeHtml(appointment.operationName || "Islem")}</strong>
      <span>${escapeHtml(appointment.date)} / ${escapeHtml(appointment.employeeName || "Calisan")}</span>
      <span>${escapeHtml(appointment.detail || "")}</span>
    </article>
  `).join("");
}

async function deleteItem(collection, id) {
  try {
    await request(`${endpoints[collection]}/${id}`, { method: "DELETE" });
    await loadAll();
    showToast("Kayit silindi.");
  } catch (error) {
    showToast(error.message);
  }
}

function sortedAppointments() {
  return [...state.appointments].sort((a, b) => apiDateToTime(a.date) - apiDateToTime(b.date));
}

function toApiDate(value) {
  const [year, month, day] = value.split("-");
  return `${day}.${month}.${year}`;
}

function apiDateToTime(value) {
  const [day, month, year] = String(value).split(".");
  return new Date(Number(year), Number(month) - 1, Number(day)).getTime();
}

function setConnection(isOk) {
  const dot = document.getElementById("statusDot");
  dot.classList.toggle("ok", isOk);
  dot.classList.toggle("error", !isOk);
  document.getElementById("connectionText").textContent = isOk ? "API bagli" : "API baglantisi yok";
}

function showToast(message) {
  const toast = document.getElementById("toast");
  toast.textContent = message;
  toast.classList.add("show");
  window.clearTimeout(showToast.timer);
  showToast.timer = window.setTimeout(() => toast.classList.remove("show"), 3200);
}

function escapeHtml(value) {
  return String(value ?? "")
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#039;");
}
