package com.ronie.ticketnest.movie;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;

public class MovieSpecification {
	public static Specification<Movies> search(MovieSearchRequest request){
		return (root, query, cb) -> {
		    List<Predicate> predicates = new ArrayList<>();
		    if(request.title()!=null&&!request.title().isBlank()) {
		    		predicates.add(
		    				cb.like(
		    						cb.lower(root.get("movie").get("title")), 
		    						"%"+request.title().toLowerCase()+"%"
		    						)
		    				);
		    }
		    if(request.genre()!=null&&!request.genre().isBlank()) {
	    		predicates.add(
	    				cb.like(
	    						cb.lower(root.get("movie").get("genre")), 
	    						"%"+request.genre().toLowerCase()+"%"
	    						)
	    				);
		    }
	    		if(request.language()!=null&&!request.language().isBlank()) {
	        		predicates.add(
	        				cb.like(
	        						cb.lower(root.get("movie").get("language")), 
	        						"%"+request.language().toLowerCase()+"%"
	        						)
	        				);
	    		}
	    		return cb.and(predicates.toArray(new Predicate[0]));
		};

	}
}
