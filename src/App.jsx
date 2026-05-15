import { useMemo, useState } from "react";
import {
  Bell,
  BellRing,
  BriefcaseBusiness,
  CheckCircle2,
  ChevronRight,
  ClipboardList,
  Code2,
  Copy,
  Filter,
  GraduationCap,
  Map,
  MapPin,
  Menu,
  Phone,
  Scissors,
  Search,
  Send,
  ShieldCheck,
  Sparkles,
  Star,
  Timer,
  UserRound,
  Wrench,
  Zap,
  CookingPot,
  Tractor
} from "lucide-react";
import { courses, stories, trades } from "./data";

const tradeIcons = {
  electrician: Zap,
  tailoring: Scissors,
  coding: Code2,
  mobile: Phone,
  food: CookingPot,
  farm: Tractor,
  all: Menu
};

const defaultProfile = {
  name: "Ravi Kumar",
  village: "Honnenahalli",
  mobile: "+91 98765 43210",
  education: "PUC completed",
  skills: "Basic tools, Kannada and English reading",
  goal: "start local self-employment within three months"
};

function getSummary(profile, course) {
  if (!course) return "";

  return `${profile.name} from ${profile.village} is interested in ${course.title} at ${course.center}, ${course.town}. The candidate has ${profile.education.toLowerCase()} and current skills in ${profile.skills.toLowerCase()}. Goal: ${profile.goal}. Suggested fit: ${course.durationLabel} ${course.trade} batch starting ${course.starts}, with outcomes in ${course.outcomes.join(", ")}. Please call ${profile.mobile} for counselling and seat confirmation.`;
}

export default function App() {
  const [selectedTrade, setSelectedTrade] = useState("all");
  const [duration, setDuration] = useState("all");
  const [jobGuarantee, setJobGuarantee] = useState(false);
  const [query, setQuery] = useState("");
  const [activeCourseId, setActiveCourseId] = useState(courses[0].id);
  const [profile, setProfile] = useState(defaultProfile);
  const [notify, setNotify] = useState(true);
  const [interest, setInterest] = useState(courses[0]);
  const [toast, setToast] = useState("");
  const [activeMobileTab, setActiveMobileTab] = useState("courses");

  const filteredCourses = useMemo(() => {
    return courses.filter((course) => {
      const matchesTrade = selectedTrade === "all" || course.trade === selectedTrade;
      const matchesDuration = duration === "all" || course.duration === duration;
      const matchesGuarantee = !jobGuarantee || course.guarantee;
      const searchText = `${course.title} ${course.center} ${course.town} ${course.trade}`.toLowerCase();
      const matchesSearch = searchText.includes(query.toLowerCase().trim());
      return matchesTrade && matchesDuration && matchesGuarantee && matchesSearch;
    });
  }, [duration, jobGuarantee, query, selectedTrade]);

  const activeCourse = courses.find((course) => course.id === activeCourseId) || filteredCourses[0] || courses[0];
  const selectedTradeMeta = trades.find((trade) => trade.id === selectedTrade) || trades[0];
  const candidateSummary = getSummary(profile, interest);
  const upcomingAlert = courses
    .filter((course) => selectedTrade === "all" || course.trade === selectedTrade)
    .sort((a, b) => Number(a.starts.replace(/\D/g, "")) - Number(b.starts.replace(/\D/g, "")))[0];

  function selectCourse(course) {
    setActiveCourseId(course.id);
    setActiveMobileTab("centers");
  }

  function markInterest(course) {
    setInterest(course);
    setActiveCourseId(course.id);
    setActiveMobileTab("apply");
    setToast(`Candidate summary generated for ${course.center}.`);

    if (notify && "Notification" in window) {
      if (Notification.permission === "granted") {
        new Notification("Namma-Skill interest sent", {
          body: `${course.title} starts on ${course.starts}.`
        });
      } else if (Notification.permission !== "denied") {
        Notification.requestPermission();
      }
    }

    window.setTimeout(() => setToast(""), 2800);
  }

  async function copySummary() {
    await navigator.clipboard.writeText(candidateSummary);
    setToast("Candidate summary copied.");
    window.setTimeout(() => setToast(""), 2200);
  }

  return (
    <div className="app-shell">
      <header className="topbar">
        <div className="brand-mark" aria-label="MindMatrix Namma-Skill">
          <span className="brand-rainbow" />
          <div>
            <strong>MindMatrix</strong>
            <span>Namma-Skill</span>
          </div>
        </div>

        <div className="topbar-actions">
          <button
            className={`icon-button ${notify ? "is-active" : ""}`}
            type="button"
            title="Training alerts"
            aria-label="Training alerts"
            onClick={() => setNotify((value) => !value)}
          >
            {notify ? <BellRing size={18} /> : <Bell size={18} />}
          </button>
          <div className="profile-pill">
            <UserRound size={16} />
            <span>{profile.village}</span>
          </div>
        </div>
      </header>

      <main className="workspace">
        <section className={`course-column mobile-tab-${activeMobileTab === "courses" ? "show" : "hide"}`}>
          <div className="section-heading">
            <div>
              <p>Project 30</p>
              <h1>Training Opportunity Tracker</h1>
            </div>
            <div className="live-stat">
              <strong>{filteredCourses.length}</strong>
              <span>batches</span>
            </div>
          </div>

          {notify && upcomingAlert && (
            <div className="alert-strip">
              <BellRing size={17} />
              <span>
                Next {selectedTradeMeta.label} batch: {upcomingAlert.title} on {upcomingAlert.starts}
              </span>
            </div>
          )}

          <div className="filter-bar" aria-label="Course filters">
            <label className="search-box">
              <Search size={17} />
              <input
                value={query}
                onChange={(event) => setQuery(event.target.value)}
                placeholder="Search course, center, town"
              />
            </label>

            <div className="segmented" aria-label="Duration">
              {[
                ["all", "All"],
                ["short", "Short"],
                ["long", "Long"]
              ].map(([value, label]) => (
                <button
                  key={value}
                  type="button"
                  className={duration === value ? "selected" : ""}
                  onClick={() => setDuration(value)}
                >
                  {label}
                </button>
              ))}
            </div>

            <label className="toggle-row">
              <input
                type="checkbox"
                checked={jobGuarantee}
                onChange={(event) => setJobGuarantee(event.target.checked)}
              />
              <span />
              Job guarantee
            </label>
          </div>

          <div className="trade-scroll" aria-label="Trade categories">
            {trades.map((trade) => {
              const Icon = tradeIcons[trade.id] || BriefcaseBusiness;
              return (
                <button
                  key={trade.id}
                  type="button"
                  className={`trade-chip ${selectedTrade === trade.id ? "selected" : ""}`}
                  onClick={() => setSelectedTrade(trade.id)}
                >
                  <span style={{ "--chip-color": trade.color }} />
                  <Icon size={16} />
                  {trade.label}
                </button>
              );
            })}
          </div>

          <div className="course-list">
            {filteredCourses.map((course) => {
              const trade = trades.find((item) => item.id === course.trade);
              return (
                <article
                  className={`course-card ${activeCourse.id === course.id ? "selected" : ""}`}
                  key={course.id}
                >
                  <button className="course-main" type="button" onClick={() => selectCourse(course)}>
                    <span className="trade-dot" style={{ "--dot": trade?.color || "#334155" }} />
                    <div>
                      <h2>{course.title}</h2>
                      <p>{course.center} · {course.town}</p>
                      <div className="course-meta">
                        <span><Timer size={14} /> {course.durationLabel}</span>
                        <span><MapPin size={14} /> {course.distance}</span>
                        {course.guarantee && <span><ShieldCheck size={14} /> Guarantee</span>}
                      </div>
                    </div>
                    <ChevronRight size={19} />
                  </button>
                  <div className="course-actions">
                    <span>{course.seats} seats · Starts {course.starts}</span>
                    <button type="button" onClick={() => markInterest(course)}>
                      <Send size={15} />
                      I&apos;m interested
                    </button>
                  </div>
                </article>
              );
            })}

            {filteredCourses.length === 0 && (
              <div className="empty-state">
                <Filter size={28} />
                <h2>No matching batches</h2>
                <p>Try another trade or duration.</p>
              </div>
            )}
          </div>
        </section>

        <section
          className={`detail-column mobile-tab-${
            activeMobileTab === "centers" || activeMobileTab === "stories" ? "show" : "hide"
          }`}
        >
          <div className={`map-panel mobile-section-${activeMobileTab === "centers" ? "show" : "hide"}`}>
            <div className="panel-title">
              <div>
                <p>Center Map</p>
                <h2>{activeCourse.town} district view</h2>
              </div>
              <Map size={20} />
            </div>

            <div className="district-map" aria-label="Training centers map">
              <span className="river-line" />
              <span className="road-line road-one" />
              <span className="road-line road-two" />
              {courses.map((course) => (
                <button
                  key={course.id}
                  type="button"
                  className={`map-marker ${course.id === activeCourse.id ? "selected" : ""}`}
                  style={{ left: `${course.x}%`, top: `${course.y}%` }}
                  title={`${course.center}, ${course.town}`}
                  onClick={() => setActiveCourseId(course.id)}
                >
                  <MapPin size={17} />
                </button>
              ))}
            </div>

            <div className="center-detail">
              <div>
                <h2>{activeCourse.center}</h2>
                <p>{activeCourse.summary}</p>
              </div>
              <dl>
                <div>
                  <dt>Trainer</dt>
                  <dd>{activeCourse.trainer}</dd>
                </div>
                <div>
                  <dt>Eligibility</dt>
                  <dd>{activeCourse.eligibility}</dd>
                </div>
                <div>
                  <dt>Stipend</dt>
                  <dd>{activeCourse.stipend}</dd>
                </div>
                <div>
                  <dt>Contact</dt>
                  <dd>{activeCourse.contact}</dd>
                </div>
              </dl>
              <button className="primary-action" type="button" onClick={() => markInterest(activeCourse)}>
                <Sparkles size={16} />
                Generate candidate summary
              </button>
            </div>
          </div>

          <div className={`stories-panel mobile-section-${activeMobileTab === "stories" ? "show" : "hide"}`}>
            <div className="panel-title">
              <div>
                <p>Success Stories</p>
                <h2>Local outcomes</h2>
              </div>
              <Star size={20} />
            </div>

            <div className="story-grid">
              {stories.map((story) => (
                <article className="story-card" key={story.name}>
                  <img src={story.image} alt={`${story.name} from ${story.village}`} />
                  <div>
                    <span>{story.trade}</span>
                    <h3>{story.name}, {story.village}</h3>
                    <p>{story.outcome}</p>
                    <strong>{story.earnings}</strong>
                  </div>
                </article>
              ))}
            </div>
          </div>
        </section>

        <aside className={`apply-column mobile-tab-${activeMobileTab === "apply" ? "show" : "hide"}`}>
          <div className="panel-title">
            <div>
              <p>Apply</p>
              <h2>Candidate profile</h2>
            </div>
            <ClipboardList size={20} />
          </div>

          <div className="profile-form">
            {[
              ["name", "Name"],
              ["village", "Village"],
              ["mobile", "Mobile"],
              ["education", "Education"],
              ["skills", "Skills"],
              ["goal", "Goal"]
            ].map(([key, label]) => (
              <label key={key}>
                <span>{label}</span>
                <input
                  value={profile[key]}
                  onChange={(event) => setProfile((current) => ({ ...current, [key]: event.target.value }))}
                />
              </label>
            ))}
          </div>

          <div className="summary-box">
            <div className="summary-header">
              <div>
                <p>Generated Summary</p>
                <h3>{interest.title}</h3>
              </div>
              <CheckCircle2 size={20} />
            </div>
            <p>{candidateSummary}</p>
            <div className="summary-actions">
              <button type="button" onClick={copySummary}>
                <Copy size={15} />
                Copy
              </button>
              <button type="button" onClick={() => setToast("Center notified for counselling call.")}>
                <Send size={15} />
                Send
              </button>
            </div>
          </div>

          <div className="impact-panel">
            <h3>Impact goals</h3>
            <ul>
              <li><GraduationCap size={16} /> Skill India bridge for rural youth</li>
              <li><BriefcaseBusiness size={16} /> Faster job-ready course discovery</li>
              <li><ShieldCheck size={16} /> Equal opportunity across villages</li>
            </ul>
          </div>
        </aside>
      </main>

      <nav className="mobile-nav" aria-label="App sections">
        {[
          ["courses", "Courses", Search],
          ["centers", "Centers", MapPin],
          ["stories", "Stories", Star],
          ["apply", "Apply", ClipboardList]
        ].map(([id, label, Icon]) => (
          <button
            key={id}
            type="button"
            className={activeMobileTab === id ? "selected" : ""}
            onClick={() => setActiveMobileTab(id)}
          >
            <Icon size={18} />
            {label}
          </button>
        ))}
      </nav>

      {toast && <div className="toast">{toast}</div>}
    </div>
  );
}
