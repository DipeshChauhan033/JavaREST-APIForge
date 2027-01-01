package tech.restAPIDev.repository.db1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tech.restAPIDev.entity.db1.DataEntity;


@Repository
public interface DataRepository extends JpaRepository<DataEntity,Integer>{

}
