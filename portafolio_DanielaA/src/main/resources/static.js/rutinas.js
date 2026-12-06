<!-- Fragmento: tarjetas de productos -->
<div th:fragment="tarjetas">

    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">

        <div class="col"
             th:each="producto : ${productos}">

            <div class="card h-100 shadow-sm">

                <!-- Imagen del producto -->
                <img th:src="@{${producto.rutaImagen}}"
                     class="card-img-top"
                     alt="Imagen del producto"
                     style="height: 200px; object-fit: contain;"/>

                <div class="card-body">

                    <!-- Nombre del producto -->
                    <h5 class="card-title"
                        th:text="${producto.descripcion}">
                        Nombre del producto
                    </h5>

                    <!-- Detalle del producto -->
                    <p class="card-text"
                       th:text="${producto.detalle}">
                        Detalle del producto
                    </p>

                    <!-- Precio -->
                    <h5 class="text-primary">
                        ₡
                        <span th:text="${#numbers.formatDecimal(producto.precio, 1, 'POINT', 2, 'COMMA')}">
                            0.00
                        </span>
                    </h5>

                    <!-- Existencias -->
                    <p class="mb-2">
                        <strong>Existencias:</strong>
                        <span th:text="${producto.existencias}">
                            0
                        </span>
                    </p>

                    <!-- Formulario para agregar al carrito -->
                    <form th:action="@{/carrito/agregar}"
                          method="post">

                        <input type="hidden"
                               name="idProducto"
                               th:value="${producto.idProducto}"/>

                        <div class="mb-3">

                            <label class="form-label">
                                Cantidad
                            </label>

                            <input type="number"
                                   name="cantidad"
                                   class="form-control"
                                   value="1"
                                   min="1"
                                   th:max="${producto.existencias}"
                                   required/>

                        </div>

                        <button type="button"
                                class="btn btn-primary w-100"
                                onclick="addCart(this.form)">

                            <i class="fas fa-cart-plus me-1"></i>
                            Agregar al carrito

                        </button>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>