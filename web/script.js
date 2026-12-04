
const destinationGrid = document.querySelector("#destination-grid");
const destinationList = document.querySelector("#destination-list");
const destinationDetails = document.querySelector("#destination-details");

async function loadDestinations() {
    if (!destinationGrid) return;


    try {
        const url = SHOWCASE_CONFIG.url + "/rest/v1/destinations?order=id.desc";

        const response = await fetch(url, {
            headers: { apikey: SHOWCASE_CONFIG.key },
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

            const name = document.createElement("h3");
            name.textContent = destination.name;

            const country = document.createElement("p");
            country.className = "destination-country";
            country.textContent = destination.country;

            const button = document.createElement("button");
            button.className = "destination-button";
            button.textContent = "View Details";

            button.addEventListener("click", () => {
                destinationList.hidden = true;
                destinationDetails.hidden = false;

                document.querySelector("#detail-status").textContent = "";
                document.querySelector("#detail-image").src = destination.image_url;
                document.querySelector("#detail-image").alt = destination.name;
                document.querySelector("#detail-category").textContent = destination.country;
                document.querySelector("#detail-title").textContent = destination.name;
                document.querySelector("#detail-description").textContent = destination.description;
                document.querySelector("#detail-best-time").textContent = "Best Time to Visit: " + destination.best_time;
                document.querySelector("#detail-attractions").textContent = "Attractions: " + destination.attractions;
            });

            info.append(name, country, button);
            card.append(image, info);

            destinationGrid.appendChild(card);
        }
    } catch (error) {
        destinationGrid.textContent = "Could not load destinations.";
        console.error("Supabase error:", error);
    }
}

if (destinationGrid) loadDestinations();
