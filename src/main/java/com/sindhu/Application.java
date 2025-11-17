package com.sindhu;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Application {
	
	//@Autowired
	//LibraryRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception {
//		// TODO Auto-generated method stub
//		
//		Library lib = repository.findById("fdsefr343").get();
//		System.out.println(lib.getAuthor());
//		
//		Library en = new Library();
//		
//		en.setAisle(123);
//		en.setAuthor("Rahul");
//		en.setBook_name("DevOps");
//		en.setIsbn("lkhs");
//		en.setId("lkhs123");
//		//repository.save(en);
//		
//		List<Library> all = repository.findAll();
//		
//		for(Library item : all)
//		{
//			System.out.println(item.getBook_name());
//		}	
//		
//		repository.delete(en);
//		
//	}

}
