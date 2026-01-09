package com.example.demo.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entities.Notification;

public interface NotificationRepositories extends JpaRepository<Notification,Long>{
}
