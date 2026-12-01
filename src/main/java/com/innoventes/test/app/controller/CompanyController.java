package com.innoventes.test.app.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.innoventes.test.app.dto.CompanyDTO;
import com.innoventes.test.app.entity.Company;
import com.innoventes.test.app.exception.ValidationException;
import com.innoventes.test.app.mapper.CompanyMapper;
import com.innoventes.test.app.service.CompanyService;

@RestController
@RequestMapping("/api/v1")
public class CompanyController {

	@Autowired
	private CompanyMapper companyMapper;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private MessageSource messageSource;

	@GetMapping(value = "/companies/{id}")
	public ResponseEntity<CompanyDTO> getCompany(@PathVariable(value = "id") Long id) {
		Company company = companyService.getCompany(id);
		CompanyDTO companyDTO = companyMapper.getCompanyDTO(company);
		return ResponseEntity.ok(companyDTO);
	}

	@GetMapping(value = "/companies/code/{companyCode}")
	public ResponseEntity<CompanyDTO> getCompanyByCode(@PathVariable(value = "companyCode") String companyCode) {
		Company company = companyService.getCompanyByCode(companyCode);
		CompanyDTO companyDTO = companyMapper.getCompanyDTO(company);
		return ResponseEntity.ok(companyDTO);
	}

	@GetMapping("/companies")
	public ResponseEntity<List<CompanyDTO>> getAllCompanies() {
		List<Company> companyList = companyService.getAllCompanies();
		
		List<CompanyDTO> companyDTOList = new ArrayList<CompanyDTO>();
		
		for (Company entity : companyList) {
			companyDTOList.add(companyMapper.getCompanyDTO(entity));
		}

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
		return ResponseEntity.status(HttpStatus.OK).location(location).body(companyDTOList);
	}

	@PostMapping("/companies")
	public ResponseEntity<CompanyDTO> addCompany(@Valid @RequestBody CompanyDTO companyDTO)
			throws ValidationException {
		Company company = companyMapper.getCompany(companyDTO);
		//perform validation on the company object before saving it to the database
		if (company.getWebSiteURL() != null && !company.getWebSiteURL().matches("^(http|https)://[\\w\\-]+(\\.[\\w\\-]+)*(/[\\w\\-\\.~]*)*(\\?[\\w\\-\\.~]*(=[\\w\\-\\.~]*)?(&[\\w\\-\\.~]*(=[\\w\\-\\.~]*)?)*)?(#[\\w\\-\\.~]*)?$")) {
			company.setWebSiteURL(null);
		}
		Company newCompany = companyService.addCompany(company);
		CompanyDTO newCompanyDTO = companyMapper.getCompanyDTO(newCompany);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(newCompany.getId())
				.toUri();
		return ResponseEntity.created(location).body(newCompanyDTO);
	}

	@PutMapping(value = "/companies/{id}")
	public ResponseEntity<CompanyDTO> updateCompany(@PathVariable(value = "id") Long id,
			@Valid @RequestBody CompanyDTO companyDTO) throws ValidationException {
		Company company = companyMapper.getCompany(companyDTO);
		if (company.getWebSiteURL() != null && !company.getWebSiteURL().matches("^(http|https)://[\\w\\-]+(\\.[\\w\\-]+)*(/[\\w\\-\\.~]*)*(\\?[\\w\\-\\.~]*(=[\\w\\-\\.~]*)?(&[\\w\\-\\.~]*(=[\\w\\-\\.~]*)?)*)?(#[\\w\\-\\.~]*)?$")) {
			company.setWebSiteURL(null);
		}
		Company updatedCompany = companyService.updateCompany(id, company);
		CompanyDTO updatedCompanyDTO = companyMapper.getCompanyDTO(updatedCompany);

		URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
		return ResponseEntity.status(HttpStatus.OK).location(location).body(updatedCompanyDTO);
	}

	@DeleteMapping(value = "/companies/{id}")
	public ResponseEntity<CompanyDTO> deleteCompany(@PathVariable(value = "id") Long id) {
		companyService.deleteCompany(id);
		return ResponseEntity.noContent().build();
	}

	@PatchMapping(value = "/companies/{id}")
	public ResponseEntity<CompanyDTO> partialUpdateCompany(@PathVariable(value = "id") Long id,
			@Valid @RequestBody CompanyDTO companyDTO) {
		Company existingCompany = companyService.getCompany(id);
		Company companyToUpdate = companyMapper.getCompany(companyDTO);
		Company updatedCompany = companyService.partialUpdateCompany(existingCompany, companyToUpdate);
		return ResponseEntity.ok(companyMapper.getCompanyDTO(updatedCompany));
	}

	public String getMessage(String exceptionCode) {
		return messageSource.getMessage(exceptionCode, null, LocaleContextHolder.getLocale());
	}

}
