window.onload = function () {
    const ui = SwaggerUIBundle({
        url: "/v3/api-docs",
        dom_id: "#swagger-ui",
        deepLinking: true,
        presets: [SwaggerUIBundle.presets.apis, SwaggerUIStandalonePreset],
        plugins: [SwaggerUIBundle.plugins.DownloadUrl],
        layout: "BaseLayout",
        persistAuthorization: true,
        requestInterceptor: (req) => {
            const token = localStorage.getItem("jwtToken") || "";
            if (token) {
                req.headers["Authorization"] = `Bearer ${token}`;
            }
            return req;
        },
    });


    const topbar = document.querySelector(".topbar .wrapper");
    if (topbar) {
        const box = document.createElement("div");
        box.className = "jwt-box";
        box.innerHTML = `
      <input id="jwtInput" class="jwt-input" placeholder="Pega aquí tu JWT (sin 'Bearer ')" />
      <button id="jwtSave" class="jwt-btn" title="Guardar token para esta sesión">Guardar</button>
      <button id="jwtClear" class="jwt-btn" title="Borrar token">Borrar</button>
    `;
        topbar.prepend(box);


        const saved = localStorage.getItem("jwtToken") || "";
        if (saved) document.getElementById("jwtInput").value = saved;


        document.getElementById("jwtSave").addEventListener("click", () => {
            const token = document.getElementById("jwtInput").value.trim();
            localStorage.setItem("jwtToken", token);
            try {
                ui.authActions.authorize({
                    bearerAuth: {
                        name: "bearerAuth",
                        schema: { type: "http", scheme: "bearer", bearerFormat: "JWT" },
                        value: `Bearer ${token}`,
                    },
                });
            } catch (e) {
                // noop
            }

            alert("Token guardado 👍");
        });

        document.getElementById("jwtClear").addEventListener("click", () => {
            localStorage.removeItem("jwtToken");
            document.getElementById("jwtInput").value = "";
            alert("Token borrado");
        });
    }
};
