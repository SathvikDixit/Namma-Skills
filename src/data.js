export const trades = [
  { id: "all", label: "All", color: "#334155" },
  { id: "electrician", label: "Electrician", color: "#0f766e" },
  { id: "tailoring", label: "Tailoring", color: "#be123c" },
  { id: "coding", label: "Coding", color: "#2563eb" },
  { id: "mobile", label: "Mobile Repair", color: "#7c2d12" },
  { id: "food", label: "Food Processing", color: "#b45309" },
  { id: "farm", label: "Farm Tools", color: "#15803d" }
];

export const courses = [
  {
    id: 1,
    title: "Solar Electrician Starter Batch",
    trade: "electrician",
    duration: "short",
    durationLabel: "45 days",
    starts: "May 14",
    center: "Kaveri Rural Skill Centre",
    town: "Mandya",
    distance: "4.2 km",
    stipend: "Rs 1,500",
    seats: 12,
    guarantee: true,
    trainer: "Ramesh K.",
    contact: "+91 90000 11001",
    x: 68,
    y: 42,
    outcomes: ["House wiring basics", "Solar panel servicing", "Tool kit orientation"],
    eligibility: "SSLC pass or hands-on electrical interest",
    summary:
      "Short-term course for youth who want quick entry into wiring, inverter support, and solar maintenance work."
  },
  {
    id: 2,
    title: "Industrial Sewing and Boutique Setup",
    trade: "tailoring",
    duration: "long",
    durationLabel: "90 days",
    starts: "May 21",
    center: "Sri Lakshmi Vocational Hub",
    town: "Maddur",
    distance: "9.8 km",
    stipend: "Rs 2,000",
    seats: 18,
    guarantee: true,
    trainer: "Shaila M.",
    contact: "+91 90000 11002",
    x: 42,
    y: 58,
    outcomes: ["Machine operation", "Blouse and uniform stitching", "Self-employment pricing"],
    eligibility: "Open to beginners",
    summary:
      "Longer course with practice hours, order handling, and micro-business support for home-based tailoring."
  },
  {
    id: 3,
    title: "Mobile Phone Repair Counter",
    trade: "mobile",
    duration: "short",
    durationLabel: "30 days",
    starts: "May 11",
    center: "Taluk Youth Training Room",
    town: "Srirangapatna",
    distance: "6.5 km",
    stipend: "Rs 1,000",
    seats: 9,
    guarantee: false,
    trainer: "Imran P.",
    contact: "+91 90000 11003",
    x: 58,
    y: 27,
    outcomes: ["Screen replacement", "Battery diagnostics", "Counter service workflow"],
    eligibility: "PUC preferred",
    summary:
      "Fast practical batch for common smartphone repairs and service desk basics."
  },
  {
    id: 4,
    title: "Village Web Services Assistant",
    trade: "coding",
    duration: "long",
    durationLabel: "75 days",
    starts: "Jun 03",
    center: "Digital Grama Lab",
    town: "Pandavapura",
    distance: "13.1 km",
    stipend: "Rs 2,500",
    seats: 15,
    guarantee: true,
    trainer: "Nandini S.",
    contact: "+91 90000 11004",
    x: 32,
    y: 34,
    outcomes: ["HTML forms", "Government portal support", "Basic data entry automation"],
    eligibility: "Basic computer knowledge",
    summary:
      "Builds digital service skills for village kiosks, local shops, and small business support work."
  },
  {
    id: 5,
    title: "Millet Snacks and Packaging",
    trade: "food",
    duration: "short",
    durationLabel: "21 days",
    starts: "May 18",
    center: "Women Enterprise Kitchen",
    town: "Nagamangala",
    distance: "18.4 km",
    stipend: "Rs 800",
    seats: 20,
    guarantee: false,
    trainer: "Geetha R.",
    contact: "+91 90000 11005",
    x: 75,
    y: 70,
    outcomes: ["Hygiene process", "Batch costing", "Local shop supply"],
    eligibility: "Open to self-help group members",
    summary:
      "Hands-on food processing course for small group businesses and local packaged snacks."
  },
  {
    id: 6,
    title: "Farm Pump and Sprayer Service",
    trade: "farm",
    duration: "short",
    durationLabel: "35 days",
    starts: "Jun 09",
    center: "Krishi Equipment Shed",
    town: "Malavalli",
    distance: "21.0 km",
    stipend: "Rs 1,200",
    seats: 10,
    guarantee: true,
    trainer: "Devaraj H.",
    contact: "+91 90000 11006",
    x: 50,
    y: 78,
    outcomes: ["Pump repair", "Sprayer maintenance", "Seasonal service planning"],
    eligibility: "Mechanical interest",
    summary:
      "Practical repair training for youth who want seasonal farm equipment service income."
  }
];

export const stories = [
  {
    name: "Asha",
    village: "Maddur",
    trade: "Tailoring",
    outcome: "Started uniform stitching orders for two nearby schools.",
    earnings: "Rs 12k/month",
    image:
      "https://images.unsplash.com/photo-1551836022-d5d88e9218df?auto=format&fit=crop&w=900&q=80"
  },
  {
    name: "Manjunath",
    village: "Srirangapatna",
    trade: "Mobile Repair",
    outcome: "Runs an evening repair counter with a local stationery shop.",
    earnings: "Rs 9k/month",
    image:
      "https://images.unsplash.com/photo-1581091226033-d5c48150dbaa?auto=format&fit=crop&w=900&q=80"
  },
  {
    name: "Kavya",
    village: "Pandavapura",
    trade: "Digital Services",
    outcome: "Handles forms, scanning, and online applications for her gram panchayat area.",
    earnings: "Rs 15k/month",
    image:
      "https://images.unsplash.com/photo-1516321318423-f06f85e504b3?auto=format&fit=crop&w=900&q=80"
  }
];
