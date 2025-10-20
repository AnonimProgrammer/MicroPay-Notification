package com.micropay.notification.repo;

import com.micropay.notification.model.entity.InboxEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface InboxRepository extends JpaRepository<InboxEntity, UUID> {

}
