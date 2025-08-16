package com.login360.spec;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;

import com.login360.dto.TransactionSearchDto;
import com.login360.model.Transaction;
import com.login360.util.DateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionReportSpecification {

	@Autowired
	TransactionSearchDto transactionSearchDto;

	public static Specification<Transaction> hasDate(String startDate, String endDate) {
		return (Root<Transaction> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			Date fromDate = null;
			Date toDate = null;
			if (startDate != null) {
				fromDate = DateUtil.converStringToDate(startDate);
			}
			if (endDate != null) {
				toDate = DateUtil.converStringToDate(endDate);
			}
			final Expression<Date> date = builder.function("TO_DATE", Date.class, root.get("tDate"),
					builder.literal("YYYY-Mon-DD"));
			return builder.between(date, fromDate, toDate);
		};
	}

	public static Specification<Transaction> hasBranch(String branchCode) {
		return (Root<Transaction> root, CriteriaQuery<?> query,
				CriteriaBuilder builder) -> branchCode != null && !branchCode.isEmpty()
						? builder.equal(root.get("branch").get("branchCode"), branchCode)
						: builder.conjunction();
	}

	public static Specification<Transaction> filterByCriteria(TransactionSearchDto transactionSearchDto) {
		return (Root<Transaction> root, CriteriaQuery<?> query, CriteriaBuilder builder) -> {
			Predicate predicate = builder.conjunction();
			predicate = builder.and(predicate,
					hasDate(transactionSearchDto.getFromDate(), transactionSearchDto.getToDate()).toPredicate(root,
							query, builder));
			predicate = builder.and(predicate,
					hasBranch(transactionSearchDto.getBranchCode()).toPredicate(root, query, builder));
			return predicate;
		};
	}
}
