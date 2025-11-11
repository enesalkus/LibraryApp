package com.libraryapp.library;

import com.libraryapp.library.config.LibraryConfig;
import com.libraryapp.library.model.Library;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(LibraryConfig.class);

        Library library = context.getBean(Library.class);
        System.out.println(library);

        context.close();
    }
}
