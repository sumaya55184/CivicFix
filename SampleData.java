/** Starting data loaded into the database. */
public class SampleData {
    // {name, email, role, nid}
    public static final String[][] USERS = {
            {"CivicFix Admin", "admin@civicfix.com", "admin", "1000000001"},
            {"Department Officer", "officer@civicfix.com", "department", "1000000002"},
            {"Rahim Ahmed", "rahim@mail.com", "citizen", "1990000003"},
            {"Karim Hossain", "karim@mail.com", "citizen", "1990000004"},
            {"Nusrat Jahan", "nusrat@mail.com", "citizen", "1990000005"},
            {"Sumaya Akter", "sumaya@mail.com", "citizen", "1990000006"},
            {"Tanvir Ahmed", "tanvir@mail.com", "citizen", "1990000007"},
            {"Farhana Islam", "farhana@mail.com", "citizen", "1990000008"}};

    public static final String[][] CATEGORIES = {
            {"Road Damage", "Broken roads, potholes and damaged streets"},
            {"Water Supply", "Water leakage or supply problems"},
            {"Drainage Issues", "Blocked drains and flooding"},
            {"Garbage Pileups", "Uncollected waste and bins"},
            {"Streetlights", "Broken poles and dark zones"}};

    public static final String[][] DEPARTMENTS = {
            {"Roads & Highways", "roads@city.gov"},
            {"Water Authority", "water@city.gov"},
            {"Drainage Authority", "drain@city.gov"},
            {"Waste Management", "waste@city.gov"},
            {"Electricity Board", "power@city.gov"}};

    // {citizen email, category, title, status, department (or null), submitted_at}
    public static final String[][] COMPLAINTS = {
            {"rahim@mail.com", "Road Damage", "Large pothole on Mirpur Road near bus stop", "Resolved", "Roads & Highways", "2026-12-01 09:15:00"},
            {"karim@mail.com", "Drainage Issues", "Blocked drain causing waterlogging in Block C", "In Progress", "Drainage Authority", "2026-12-02 11:30:00"},
            {"nusrat@mail.com", "Garbage Pileups", "Garbage not collected for one week at Sector 7", "Resolved", "Waste Management", "2026-12-02 16:45:00"},
            {"sumaya@mail.com", "Streetlights", "Streetlight not working on Lane 12", "In Progress", "Electricity Board", "2026-12-03 19:10:00"},
            {"tanvir@mail.com", "Water Supply", "Water pipe leakage in front of the market", "Resolved", "Water Authority", "2026-12-04 08:20:00"},
            {"rahim@mail.com", "Garbage Pileups", "Overflowing dustbin near the school gate", "Pending", null, "2026-12-05 10:00:00"},
            {"farhana@mail.com", "Road Damage", "Broken road surface after recent rain", "In Progress", "Roads & Highways", "2026-12-06 13:25:00"},
            {"karim@mail.com", "Streetlights", "Dark zone near the park, three poles broken", "Pending", null, "2026-12-07 20:05:00"},
            {"nusrat@mail.com", "Drainage Issues", "Open drain without cover near the mosque", "In Progress", "Drainage Authority", "2026-12-08 09:40:00"},
            {"sumaya@mail.com", "Water Supply", "Low water pressure for three days", "Resolved", "Water Authority", "2026-12-09 07:55:00"},
            {"tanvir@mail.com", "Road Damage", "Pothole on the highway service lane", "Pending", null, "2026-12-10 15:30:00"},
            {"farhana@mail.com", "Garbage Pileups", "Illegal waste dumping at the corner plot", "Pending", null, "2026-12-11 12:15:00"}};

    // {index in COMPLAINTS, rating, comment} - only for Resolved complaints
    public static final String[][] FEEDBACK = {
            {"0", "5", "Pothole fixed within three days. Excellent work!"},
            {"2", "4", "Garbage was cleared, but it took a few days."},
            {"4", "3", "Leak repaired, road is still wet and needs cleaning."}};
}
