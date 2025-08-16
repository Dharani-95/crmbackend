package com.login360.spec;

import java.util.Date;

import org.springframework.data.jpa.domain.Specification;

import com.login360.dto.StudentSearchDto;
import com.login360.model.StudentAttendance;
import com.login360.util.DateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StudentReportSpecification {

	public static Specification<StudentAttendance> hasDate(String startDate, String endDate) {

		return (Root<StudentAttendance> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			final Expression<Date> expDate = builder.function("TO_DATE", Date.class,
					root.get("studentAttendanceInfo").get("attDate"), builder.literal("YYYY-Mon-DD"));
			Date fromDate = null;
			Date toDate = null;
			if (startDate != null) {
				fromDate = DateUtil.converStringToDate(startDate);
			}
			if (endDate != null) {
				toDate = DateUtil.converStringToDate(endDate);
			}
			if (startDate == null && endDate == null) {
				return builder.conjunction();
			} else if (startDate != null && endDate != null) {
				return builder.between(expDate, fromDate, toDate);
			} else if (startDate != null) {
				return builder.greaterThanOrEqualTo(expDate, fromDate);
			} else {
				return builder.lessThanOrEqualTo(expDate, toDate);
			}

		};
	}

	public static Specification<StudentAttendance> hasBatch(long batchId) {
		return (Root<StudentAttendance> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> batchId > 0
				? builder.equal(root.get("studentAttendanceInfo").get("batch").get("id"), batchId)
				: builder.conjunction();
	}

	public static Specification<StudentAttendance> hasAttendaceType(String attendanceType) {
		return (Root<StudentAttendance> root, CriteriaQuery<?> query,
				CriteriaBuilder builder) -> (attendanceType != null && "present".equalsIgnoreCase(attendanceType))
						? builder.equal(root.get("attendance"), true)
						: (attendanceType != null && "absent".equalsIgnoreCase(attendanceType))
								? builder.equal(root.get("attendance"), false)
								: builder.conjunction();
	}

	public static Specification<StudentAttendance> filterByCriteria(StudentSearchDto studentSearchDto) {
		return (Root<StudentAttendance> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			Predicate predicate = builder.conjunction();
			predicate = builder.and(predicate, hasBatch(studentSearchDto.getBatch()).toPredicate(root, query, builder));
			predicate = builder.and(predicate, hasDate(studentSearchDto.getFromDate(), studentSearchDto.getToDate())
					.toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasAttendaceType(studentSearchDto.getAttendanceType()).toPredicate(root, query, builder));
			return predicate;
		};
	}

}
