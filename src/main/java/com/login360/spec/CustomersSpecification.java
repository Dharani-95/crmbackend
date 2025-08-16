package com.login360.spec;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.login360.dto.CrmSearchDto;
import com.login360.model.Customers;
import com.login360.util.DateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CustomersSpecification {

	public static final String LAST_MODIFIED = "lastModifiedDate";

	public static Specification<Customers> hasStatus(List<String> status) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			if (status == null || status.isEmpty()) {
				return builder.conjunction();
			}
			final List<Predicate> predicates = new ArrayList<>();
			status.forEach(s -> predicates.add(builder.equal(root.get("status").get("code"), s)));
			return builder.or(predicates.toArray(new Predicate[0])); // Combine with OR
		};
	}

	public static Specification<Customers> hasLocation(String location) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> location != null
				&& !location.isEmpty() ? builder.equal(root.get("location"), location) : builder.conjunction();
	}

	public static Specification<Customers> hasBranch(String branchCode) {
		return (Root<Customers> root, CriteriaQuery<?> query,
				CriteriaBuilder builder) -> branchCode != null && !branchCode.isEmpty()
						? builder.equal(root.get("branch").get("branchCode"), branchCode)
						: builder.conjunction();
	}

	public static Specification<Customers> hasPriority(String priority) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> priority != null
				&& !priority.isEmpty() ? builder.equal(root.get("priority"), priority) : builder.conjunction();
	}

	public static Specification<Customers> hasAssignee(String assignee) {
		return (Root<Customers> root, CriteriaQuery<?> query,
				CriteriaBuilder builder) -> assignee != null && !assignee.isEmpty()
						? builder.equal(root.get("assignee").get("uid"), assignee)
						: builder.conjunction();
	}

	public static Specification<Customers> hasCourse(String course) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> course != null
				&& !course.isEmpty() ? builder.equal(root.get("course").get("code"), course) : builder.conjunction();
	}

	public static Specification<Customers> hasClassType(String classType) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> classType != null
				&& !classType.isEmpty() ? builder.equal(root.get("classType"), classType) : builder.conjunction();
	}

	public static Specification<Customers> hasLead(List<String> lead) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			if (lead == null || lead.isEmpty()) {
				return builder.conjunction();
			} else {
				final List<Predicate> predicates = new ArrayList<>();
				lead.forEach(s -> predicates.add(builder.equal(root.get("leads").get("code"), s)));
				return builder.or(predicates.toArray(new Predicate[0]));
			}
		};
	}

	public static Specification<Customers> hasDates(String startDate, String endDate, String dateSearchType) {
		Date fromDate = null;
		Date toDate = null;
		if (startDate != null) {
			fromDate = DateUtil.converStringToDate(startDate);
		}
		if (endDate != null) {
			toDate = DateUtil.converStringToDate(endDate);
		}
		if ("ENQ".equalsIgnoreCase(dateSearchType)) {
			return searchByDates(fromDate, toDate, "enquiryDate");
		} else if ("JOIN".equalsIgnoreCase(dateSearchType)) {
			return searchByDates(fromDate, toDate, "joinDate");
		} else {
			return searchByDates(fromDate, toDate, LAST_MODIFIED);
		}
	}

	private static Specification<Customers> searchByDates(Date startDate, Date endDate, String searchField) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			Expression<Date> date = null;
			Path<Date> orderDatePath = null;
			if (searchField.equalsIgnoreCase(LAST_MODIFIED)) {
				orderDatePath = root.get(searchField);
				if (orderDatePath == null) {
					return builder.conjunction();
				}
			} else {
				date = builder.function("TO_DATE", Date.class, root.get(searchField), builder.literal("YYYY-Mon-DD"));
			}
			if (startDate == null && endDate == null) {
				return builder.conjunction();
			} else if (startDate != null && endDate != null) {
				return builder.between(searchField.equalsIgnoreCase(LAST_MODIFIED) ? orderDatePath : date, startDate,
						endDate);
			} else if (startDate != null) {
				return builder.greaterThanOrEqualTo(searchField.equalsIgnoreCase(LAST_MODIFIED) ? orderDatePath : date,
						startDate);
			} else {
				return builder.lessThanOrEqualTo(searchField.equalsIgnoreCase(LAST_MODIFIED) ? orderDatePath : date,
						endDate);

			}
		};

	}

	public static Specification<Customers> filterByCriteria(CrmSearchDto crmSearchDto) {
		return (Root<Customers> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			Predicate predicate = builder.conjunction();
			predicate = builder.and(predicate,
					hasStatus(crmSearchDto.getStatusCode()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasLocation(crmSearchDto.getLocation()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasAssignee(crmSearchDto.getAssigneeId()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasCourse(crmSearchDto.getCourseCode()).toPredicate(root, query, builder));
			predicate = builder.and(predicate, hasLead(crmSearchDto.getLeadCode()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasDates(crmSearchDto.getFromDate(), crmSearchDto.getToDate(), crmSearchDto.getSearchType())
							.toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasPriority(crmSearchDto.getPriority()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasClassType(crmSearchDto.getClassType()).toPredicate(root, query, builder));
			predicate = builder.and(predicate,
					hasBranch(crmSearchDto.getBranchCode()).toPredicate(root, query, builder));
			return predicate;
		};
	}

}
