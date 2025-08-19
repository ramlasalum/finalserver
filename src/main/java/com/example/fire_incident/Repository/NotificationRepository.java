//package com.example.fire_incident.Repository;
//
//import com.example.fire_incident.model.Notification;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//
//public interface NotificationRepository extends JpaRepository<Notification, Long> {
//    List<Notification> findByRecipientRole(String recipientRole);
//}
//
//
////
////package com.example.fire_incident.Repository;
////
////import com.example.fire_incident.model.Notification;
////import org.springframework.data.jpa.repository.JpaRepository;
////
////import java.util.List;
////
////public interface NotificationRepository extends JpaRepository<Notification, Long> {
////
////    // Zilizokuwepo
////    List<Notification> findByRecipientRole(String recipientRole);
////
////    // Mpya: Citizen apate zake tu kulingana na ID yake
////    List<Notification> findByRecipientRoleAndRecipientIdOrderByCreatedAtDesc(String recipientRole, Long recipientId);
////}
