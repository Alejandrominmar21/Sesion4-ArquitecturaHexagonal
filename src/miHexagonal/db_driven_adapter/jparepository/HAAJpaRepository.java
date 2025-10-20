package miHexagonal.db_driven_adapter.jparepository;

import java.util.Optional;

import miHexagonal.db_driven_adapter.domain.BookEntity;


public interface HAAJpaRepository extends Jparepository<BookEntity, Long> {

	Optional<BookEntity> findById(Long id);}