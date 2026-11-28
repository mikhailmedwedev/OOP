package org.example;

/**
 * Аттестация, запланированная по предмету в определённом семестре.
 */
public class PlannedAssessment {
    private final String subjectName;
    private final int semester;
    private final ControlType controlType;

    /**
     * Создаёт запланированную аттестацию.
     *
     * @param subjectName название предмета
     * @param semester номер семестра
     * @param controlType вид контроля
     */
    public PlannedAssessment(String subjectName, int semester, ControlType controlType) {
        if (subjectName == null || subjectName.isBlank()) {
            throw new IllegalArgumentException("Названия предмета не может быть пустым");
        }
        if (semester <= 0) {
            throw new IllegalArgumentException("Номер семестра должен быть положительным");
        }
        if (controlType == null) {
            throw new IllegalArgumentException("Вид контроля не может быть null");
        }

        this.subjectName = subjectName;
        this.semester = semester;
        this.controlType = controlType;
    }

    /**
     * Возвращает название предмета.
     *
     * @return название предмета
     */
    public String getSubjectName() {
        return subjectName;
    }

    /**
     * Возвращает номер семестра.
     *
     * @return номер семестра
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Возвращает вид контроля.
     *
     * @return вид контроля
     */
    public ControlType getControlType() {
        return controlType;
    }
}
