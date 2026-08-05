package com.ronie.ticketnest.movieshow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

public class MovieShowSpecification {
	
	public static Specification<MovieShows> search(MovieShowSearchRequest request){
		return(root,query,cb)->{
			List<Predicate> predicates=new ArrayList<>();
			if (request.theatreId() != null) {
			    predicates.add(
			        cb.equal(root.get("theatre").get("id"), request.theatreId())
			    );
			}
			
			if(request.afterTime()!=null) {
				predicates.add(
					cb.greaterThan(root.get("startTime"), request.afterTime())
				);
			}
			
			if(request.beforeTime()!=null) {
				predicates.add(
						cb.lessThan(root.get("endTime"), request.beforeTime())
				);
			}
			
			if(request.maxPrice()!=null) {
				predicates.add(
						cb.lessThan(root.get("price"), request.maxPrice())
				);
			}
			if(request.minPrice()!=null) {
				predicates.add(
						cb.greaterThan(root.get("price"), request.minPrice())
				);
			}
			
			
			return cb.and(predicates.toArray(new Predicate[0]));
		};
		
	}

}
