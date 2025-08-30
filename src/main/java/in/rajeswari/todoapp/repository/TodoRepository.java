package in.rajeswari.todoapp.repository;

import in.rajeswari.todoapp.entity.Todoentity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todoentity,Long>
{

}
