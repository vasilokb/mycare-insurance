package ru.astondevs.mycare.util.queries;


import lombok.experimental.UtilityClass;

/**
 * Утилитарный класс для запросов в базу данных
 *
 * @author Ivan Sakharov
 * @since 10/21/2025
 */
@UtilityClass
public class CustomQueries {
	
	public static final String GET_DETAILED_REPRESENTATIVE_BIO_AND_PASSPORT_BY_COMPANY_ID = """
		SELECT
		    r.id AS id,
		    cl.first_name AS firstName,
		    cl.middle_name AS middleName,
		    cl.last_name AS lastName,
		    cl.birth_date AS birthDate,
		    cl.gender AS gender,
		    cl.email AS email,
		    cl.phone AS phone,
		    cp.series AS series,
		    cp.number AS number,
		    cp.issue_date AS issueDate,
		    cp.department_code AS departmentCode,
		    cp.department AS department
		FROM client_service.representatives r
		         JOIN client_service.clients cl ON r.client_id = cl.id
		         LEFT JOIN client_service.clients_passports cp ON r.client_id = cp.client_id
		WHERE r.company_id = :companyId
		  AND
		    r.role = 'REPRESENTATIVE_ADMIN'
		order by r.id
		""";
	
	public static final String GET_ALL_DOCUMENTS_BY_COMPANY_ID = """
		SELECT
		    d.id AS id,
		    d.name AS name,
		    d.number AS number,
		    d.registrationDate AS registrationDate,
		    d.expiredAt AS expiredAt
		FROM Document d
		WHERE d.client.id = (
		    SELECT r.client.id
		    FROM Representative r
		    WHERE r.company.id = :companyId
		            AND
		          r.role = 'REPRESENTATIVE_ADMIN')
		""";
	
	public static final String GET_ALL_ADDRESSES_BY_COMPANY_ID = """
		SELECT
		    a.id AS id,
		    a.country AS country,
		    a.region AS region,
		    a.district AS district,
		    a.city AS city,
		    a.street AS street,
		    a.houseNumber AS houseNumber,
		    a.buildingNumber AS buildingNumber
		FROM CompanyAddress ca
		JOIN Address a ON a.id = ca.address.id
		WHERE ca.company.id = :companyId
		ORDER BY a.city, a.street
		""";
	
	public static final String GET_INDIVIDUAL_ADDRESSES_BY_CLIENT_ID = """
		SELECT a FROM Address a
		WHERE a.id IN (SELECT ca.address.id FROM ClientAddress ca WHERE ca.client.id = :clientId)""";
	
	public static final String GET_DETAILED_COMPANY_INFO_BY_COMPANY_ID = """
		SELECT
		    c.id AS id,
		    c.fullName AS fullName,
		    c.shortName AS shortName,
		    c.inn AS inn,
		    c.ogrn AS ogrn,
		    c.ogrnDate AS ogrnDate,
		    c.kpp AS kpp
		FROM Company c
		WHERE c.id = :companyId
		""";
	
	public static final String GET_ALL_EMPLOYEES_BY_COMPANY_ID = """
		SELECT
		    cl.id AS id,
		    r.jobTitle AS jobTitle,
		    cl.firstName AS firstName,
		    cl.middleName AS middleName,
		    cl.lastName AS lastName,
		    cl.email AS email,
		    cl.phone AS phone,
		    cl.status AS status
		FROM Representative r
		JOIN Client cl ON r.client.id = cl.id
		WHERE r.company.id = :companyId
		            AND
		      r.role = 'REPRESENTATIVE'
		ORDER BY cl.lastName, cl.firstName
		""";
}
