package tech.restAPIDev.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tech.restAPIDev.entity.DataEntity;


@Repository
public interface DataRepository extends JpaRepository<DataEntity,Integer>{

}
