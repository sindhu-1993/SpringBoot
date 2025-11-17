package com.sindhu.repository;

import java.util.List;

import com.sindhu.controller.Library;

public interface LibraryRepositoryCustom {
	
	List<Library> findAllByAuthor(String authorName);

}

