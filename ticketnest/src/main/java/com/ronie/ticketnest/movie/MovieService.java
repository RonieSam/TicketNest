package com.ronie.ticketnest.movie;

import java.util.List;

import org.springframework.stereotype.Service;



import jakarta.persistence.EntityNotFoundException;

@Service
public class MovieService {
	private final MovieRepository movieRepository;
	
	MovieService(MovieRepository movieRepository){
		this.movieRepository=movieRepository;
	}
	
	public List<MovieResponse> search(MovieSearchRequest request) {
        List<Movies> movies= movieRepository.findAll(
                MovieSpecification.search(request)
        );
        return movies.stream().map(MovieMapper::toResponse).toList();
    }
	
	
	
	public MovieResponse getMovie(Long id){
		Movies movie=movieRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Movie not found"));
		return MovieMapper.toResponse(movie);
	}

	public MovieResponse createMovie(MovieCreationDTO request) {
		Movies movie=new Movies(
					request.title(),
					request.language(),
					request.genre(),
					request.duration(),
					request.posterUrl(),
					request.certificate()
				);
		movieRepository.save(movie);
		return MovieMapper.toResponse(movie);
	}
	
	public void deleteMovie(Long id) {
		if(!movieRepository.existsById(id)) throw new EntityNotFoundException("movie not found");
		movieRepository.deleteById(id);
	}
	
//	private CustomUserDetails getAuthenticatedUser() {
//		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
//		CustomUserDetails user=(CustomUserDetails) authentication.getPrincipal();
//		return user;
//	}
//	
//	private Users getAuthenticatedUserEntity() {
//	    Long userId = getAuthenticatedUser().getId();
//	    return userRepository.getReferenceById(userId);
//	}
}
//public List<TheatreResponse> getTheatreList(){
//	CustomUserDetails user=getAuthenticatedUser();
//	List<Theatres> theatres=theatreRepository.findAllByOwnerId(user.getId());
//	return theatres.stream().map(TheatreMapper::toResponse).toList();
//}
//
//public TheatreResponse getThreatre(Long id) {
//	CustomUserDetails user=getAuthenticatedUser();
//	Theatres theatre=theatreRepository.findByOwnerIdAndId(user.getId(), id);
//	if (theatre == null) {
//	    throw new EntityNotFoundException("Theatre not found");
//	}
//	return TheatreMapper.toResponse(theatre);
//}
//
//public TheatreResponse createTheatre(CreateTheatreDTO theatreDto) {
//	Users user=getAuthenticatedUserEntity();
//	Theatres theatre=new Theatres(theatreDto.name(),theatreDto.city(),user,theatreDto.location(),theatreDto.capacity(),theatreDto.screenType(),theatreDto.seatsPerRow(),theatreDto.rows());
//	Theatres saved = theatreRepository.save(theatre);
//	return TheatreMapper.toResponse(saved);
//}
