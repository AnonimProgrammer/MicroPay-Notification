package com.docker.msnotification.repo;

import com.docker.msnotification.model.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;


public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
