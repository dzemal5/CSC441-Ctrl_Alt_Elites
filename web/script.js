
const destinationGrid = document.querySelector("#destination-grid");

async function loadDestinations() {

    if (!destinationGrid) return;

    destinationGrid.textContent = "Loading destinations...";

    try {

        const url = SHOWCASE_CONFIG.url + "/rest/v1/destinations?order=id.desc";

        const response = await fetch(url, {
            headers: { apikey: SHOWCASE_CONFIG.key }
        });

        if (!response.ok) throw new Error("HTTP " + response.status);

        const destinations = await response.json();

        destinationGrid.replaceChildren();

        for (const destination of destinations) {

            const card = document.createElement("article");
            card.className = "destination-card";

            const image = document.createElement("img");
            image.src = destination.image_url;
            image.alt = destination.name;

            const info = document.createElement("div");
            info.className = "destination-info";

            const country = document.createElement("p");
            country.className = "destination-country";
            country.textContent = destination.country;

            const name = document.createElement("h3");
            name.textContent = destination.name;

            const description = document.createElement("p");
            description.textContent = destination.description;

            const button = document.createElement("a");
            
            
            

            info.append(country, name, description, button);
            card.append(image, info);

            destinationGrid.appendChild(card);
        }

    } catch (error) {

        destinationGrid.textContent = "Could not load destinations.";
        console.error("Supabase error:", error);

    }
}

if (destinationGrid) loadDestinations();
