# DS.2E2--Ejercicio-1-Configuracion-General-de-una-Biblioteca

#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para centralizar los parámetros generales de la biblioteca (nombre, préstamos máximos y plazos) y evitar inconsistencias entre los módulos de préstamos y consultas, se aplicó el patrón **Singleton** en `ConfiguracionBiblioteca`.

* **Instancia Única Compartida (** **getInstancia()** **):** Permite que tanto el módulo de préstamos como el de consultas operen exactamente sobre el mismo objeto en memoria (comprobable por identidad de referencia `==`).
* **Constructor Privado (** **ConfiguracionBiblioteca()** **):** Impide que cualquier módulo instancie su propia configuración de manera independiente.
* **Validación de Datos y Concurrencia:** Los modificadores están sincronizados y validan que no se ingresen cadenas vacías ni valores numéricos menores o iguales a cero, asegurando la integridad de los parámetros globales.

* <img width="1280" height="248" alt="captura" src="https://github.com/user-attachments/assets/a762bb2e-89e7-4d5b-8a5d-8270282842b3" />
