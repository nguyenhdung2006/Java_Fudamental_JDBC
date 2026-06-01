package s15.lt2;

import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private ArrayList<T> subjects = new ArrayList<>();

    public void addSubject(T subject) {
        subjects.add(subject);
    }

    public void removeSubject(String code) {
        boolean found = false;

        for (int i = 0; i < subjects.size(); i++) {
            if (subjects.get(i).getCode().equalsIgnoreCase(code)) {
                subjects.remove(i);
                found = true;
                System.out.println("Xóa môn học thành công!");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy môn học có code: " + code);
        }
    }

    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống.");
            return;
        }

        for (T subject : subjects) {
            System.out.println(subject);
        }
    }

    public void searchByName(String name) {
        boolean found = false;

        for (T subject : subjects) {
            if (subject.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học phù hợp.");
        }
    }

    public void filterByCredits() {
        boolean found = false;

        for (T subject : subjects) {
            if (subject.getCredits() > 3) {
                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học nào có credits > 3.");
        }
    }
}