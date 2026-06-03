console.log("Welcome to the Community Portal");

const eventName = "Music Night";
const eventDate = "2026-06-15";
let seats = 50;

console.log(`Event: ${eventName}, Date: ${eventDate}, Seats: ${seats}`);

seats--;

console.log(`Seats after registration: ${seats}`);

class EventItem {
  constructor(id, name, date, category, location, seats, image) {
    this.id = id;
    this.name = name;
    this.date = date;
    this.category = category;
    this.location = location;
    this.seats = seats;
    this.image = image;
  }
}

EventItem.prototype.checkAvailability = function () {
  return this.seats > 0;
};

let events = [];

function addEvent(event) {
  events.push(event);
}

addEvent(new EventItem(
  1,
  "Music Night",
  "2026-06-15",
  "Music",
  "City Hall",
  10,
  "https://images.unsplash.com/photo-1501281668745-f7f57925c3b4"
));

addEvent(new EventItem(
  2,
  "Baking Workshop",
  "2026-06-20",
  "Workshop",
  "Community Center",
  8,
  "https://images.unsplash.com/photo-1486427944299-d1955d23e34d"
));

addEvent(new EventItem(
  3,
  "Football Match",
  "2026-07-01",
  "Sports",
  "Town Ground",
  12,
  "https://images.unsplash.com/photo-1431324155629-1a6deb1dec8d"
));

addEvent(new EventItem(
  4,
  "Food Festival",
  "2026-07-10",
  "Food",
  "Main Street",
  15,
  "https://images.unsplash.com/photo-1555939594-58d7cb561ad1"
));

addEvent(new EventItem(
  5,
  "Tech Talk",
  "2026-07-18",
  "Technology",
  "Digital Hall",
  20,
  "https://images.unsplash.com/photo-1516321318423-f06f85e504b3"
));

console.log(Object.entries(events[0]));

const musicEvents = events.filter(event => event.category === "Music");
console.log(musicEvents);

const formattedEvents = events.map(event => `${event.category} on ${event.name}`);
console.log(formattedEvents);

function createRegistrationTracker(category) {
  let count = 0;

  return function () {
    count++;
    console.log(`Total registrations for ${category}: ${count}`);
  };
}

const musicTracker = createRegistrationTracker("Music");

function filterEventsByCategory(category, callback) {

  const clonedEvents = [...events];

  if (category === "All") {
    callback(clonedEvents);
  }

  else {
    callback(clonedEvents.filter(event => event.category === category));
  }
}

function renderEvents(eventList) {

  const container = document.querySelector("#eventsContainer");

  container.innerHTML = "";

  const today = new Date();

  eventList.forEach(event => {

    const eventDate = new Date(event.date);

    if (eventDate < today || event.seats <= 0) {
      return;
    }

    const card = document.createElement("div");

    card.className = "card";

    const { id, name, date, category, location, seats, image } = event;

    card.innerHTML = `
    
      <img src="${image}" alt="${name}">

      <div class="card-content">

        <span class="badge">${category}</span>

        <h3>${name}</h3>

        <p><b>Date:</b> ${date}</p>

        <p><b>Location:</b> ${location}</p>

        <p><b>Available Seats:</b> 
        <span id="seat-${id}">${seats}</span></p>

        <div class="button-group">
          <button onclick="registerUser(${id})">Register</button>
          <button onclick="cancelRegistration(${id})">Cancel</button>
        </div>

      </div>
    `;

    container.appendChild(card);
  });

  updateEventDropdown(eventList);
}

function updateEventDropdown(eventList) {

  const eventSelect = document.querySelector("#eventSelect");

  eventSelect.innerHTML = `<option value="">Select Event</option>`;

  eventList.forEach(event => {

    if (event.checkAvailability()) {

      eventSelect.innerHTML += `
      
      <option value="${event.name}">
      ${event.name}
      </option>
      `;
    }
  });
}

function registerUser(eventId) {

  try {

    const event = events.find(e => e.id === eventId);

    if (!event) {
      throw new Error("Event not found");
    }

    if (event.seats <= 0) {
      throw new Error("No seats available");
    }

    event.seats--;

    document.querySelector(`#seat-${event.id}`).textContent = event.seats;

    if (event.category === "Music") {
      musicTracker();
    }

    document.querySelector("#message").innerHTML =
      `<span class="success">
      Registration successful for ${event.name}
      </span>`;

  }

  catch (error) {

    document.querySelector("#message").innerHTML =
      `<span class="error">${error.message}</span>`;
  }
}

function cancelRegistration(eventId) {

  const event = events.find(e => e.id === eventId);

  if (event) {

    event.seats++;

    document.querySelector(`#seat-${event.id}`).textContent = event.seats;

    document.querySelector("#message").innerHTML =
      `<span class="success">
      Registration cancelled for ${event.name}
      </span>`;
  }
}

document.querySelector("#categoryFilter").onchange = function () {

  filterEventsByCategory(this.value, renderEvents);
};

document.querySelector("#searchInput")
  .addEventListener("keydown", function () {

    setTimeout(() => {

      const searchText = this.value.toLowerCase();

      const searchedEvents = events.filter(event =>
        event.name.toLowerCase().includes(searchText)
      );

      renderEvents(searchedEvents);

    }, 100);
  });

document.querySelector("#registrationForm")
  .addEventListener("submit", function (event) {

    event.preventDefault();

    console.log("Form submission started");

    const name = this.elements["username"].value.trim();

    const email = this.elements["email"].value.trim();

    const selectedEvent = this.elements["eventName"].value;

    document.querySelector("#nameError").textContent = "";

    document.querySelector("#emailError").textContent = "";

    document.querySelector("#eventError").textContent = "";

    let isValid = true;

    if (name === "") {

      document.querySelector("#nameError").textContent =
        "Name is required";

      isValid = false;
    }

    if (email === "") {

      document.querySelector("#emailError").textContent =
        "Email is required";

      isValid = false;
    }

    if (selectedEvent === "") {

      document.querySelector("#eventError").textContent =
        "Please select an event";

      isValid = false;
    }

    if (!isValid) {
      return;
    }

    const userData = {
      name,
      email,
      selectedEvent
    };

    console.log("Payload:", userData);

    document.querySelector("#message").textContent =
      "Submitting registration...";

    setTimeout(() => {

      fetch("https://jsonplaceholder.typicode.com/posts", {

        method: "POST",

        body: JSON.stringify(userData),

        headers: {
          "Content-type": "application/json"
        }

      })

        .then(response => response.json())

        .then(data => {

          console.log("Server response:", data);

          document.querySelector("#message").innerHTML =
            `<span class="success">
            Registration successfully completed!
            </span>`;

          document.querySelector("#registrationForm").reset();
        })

        .catch(error => {

          console.log("Fetch error:", error);

          document.querySelector("#message").innerHTML =
            `<span class="error">
            Registration failed. Try again.
            </span>`;
        });

    }, 1500);
  });

async function fetchEventsAsync() {

  const loading = document.querySelector("#loading");

  try {

    loading.style.display = "block";

    const response = await fetch(
      "https://jsonplaceholder.typicode.com/posts?_limit=3"
    );

    const data = await response.json();

    console.log("Mock API Events:", data);
  }

  catch (error) {

    console.log("Async error:", error);
  }

  finally {

    loading.style.display = "none";
  }
}

fetchEventsAsync();

renderEvents(events);