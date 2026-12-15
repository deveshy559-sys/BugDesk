import java.util.*;

// Custom Exceptions

class DuplicateIssueException extends Exception {

    DuplicateIssueException(String msg) {

        super(msg);

    }

}

class IssueNotFoundException extends Exception {

    IssueNotFoundException(String msg) {

        super(msg);

    }

}

// TrackerBoard Class

public class TrackerBoard {

    String[] sprint = {"Backlog", "In-Progress", "Resolved"};

    ArrayList<Issue> issues = new ArrayList<>();

    HashSet<String> titles = new HashSet<>();

    Queue<Issue> queue = new LinkedList<>();

    HashMap<String, List<Issue>> developers = new HashMap<>();

    int count = 101;

    // Display Developers

    void displayDevelopers() {

        System.out.println("\nEMP ID | NAME | EMAIL");

        for (Developer d : Developer.developersList) {

            d.display();

        }

    }

    // Add Issue

    void addIssue(Issue issue) throws DuplicateIssueException {

        String title = issue.title.trim().toLowerCase();

        if (!titles.add(title)) {

            throw new DuplicateIssueException("Duplicate Title!");

        }

        issues.add(issue);

        queue.add(issue);

        System.out.println("Issue Added: " + issue.id);

    }

    // Display Issues

    void display() {

        if (issues.isEmpty()) {

            System.out.println("No Issues Found!");

            return;

        }

        for (Issue i : issues) {

            i.display();

        }

    }

    // Assign Developer

    void assign(String id, String empId)
            throws IssueNotFoundException {

        for (Developer d : Developer.developersList) {

            if (d.empId.equalsIgnoreCase(empId)) {

                for (Issue i : issues) {

                    if (i.id.equalsIgnoreCase(id)) {

                        if (!i.developer.equals("Not Assigned")) {

                            throw new IssueNotFoundException("Issue Already Assigned!");

                        }

                        i.assignTo(d.name);

                        developers.putIfAbsent(empId, new ArrayList<>());

                        developers.get(empId).add(i);

                        queue.remove(i);

                        System.out.println("Assigned to: " + d.name);

                        return;

                    }

                }

                throw new IssueNotFoundException("Issue Not Found!");

            }

        }

        throw new IssueNotFoundException("Developer Not Found!");

    }

    // Display Assigned Issues

    void displayAssignedIssues(String empId)
            throws IssueNotFoundException {

        List<Issue> list = developers.get(empId);

        if (list == null) {

            throw new IssueNotFoundException("No Issues Assigned!");

        }

        for (Issue i : list) {

            i.display();

        }

    }

    // Search Issue

    void search(String keyword) {

        boolean found = false;

        for (Issue i : issues) {

            if (i.title.toLowerCase().contains(keyword.toLowerCase())) {

                i.display();

                found = true;

            }

        }

        if (!found) {

            System.out.println("Issue Not Found!");

        }

    }

    // Sort Issues by Priority

    void sort() {

        ArrayList<Issue> openIssues = new ArrayList<>();

        for (Issue i : issues) {

            if (!i.status.equals("Resolved")) {

                openIssues.add(i);

            }

        }

        openIssues.sort(

                Comparator.comparingInt(Issue::priority).reversed()

        );

        for (Issue i : openIssues) {

            i.display();

        }

    }

    // Resolve Issue

    void resolve(String id) throws IssueNotFoundException {

        for (Issue i : issues) {

            if (i.id.equalsIgnoreCase(id)) {

                i.status = "Resolved";

                queue.remove(i);

                System.out.println("Issue Resolved!");

                return;

            }

        }

        throw new IssueNotFoundException("Issue Not Found!");

    }

}