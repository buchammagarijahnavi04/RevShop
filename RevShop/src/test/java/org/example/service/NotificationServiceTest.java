package org.example.service;

import org.example.dao.NotificationDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private NotificationDao notificationDao;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    void testNotifyBuyer_success() {
        notificationService.notifyBuyer(1, "Test message");

        verify(notificationDao).notifyBuyer(1, "INFO", "Test message");
    }

    @Test
    void testNotifyBuyer_emptyMessage() {
        notificationService.notifyBuyer(1, "");

        verify(notificationDao).notifyBuyer(1, "INFO", "");
    }

    @Test
    void testNotifySeller_success() {
        notificationService.notifySeller(2, "Order received");

        verify(notificationDao).notifySeller(2, "INFO", "Order received");
    }

    @Test
    void testNotifySeller_emptyMessage() {
        notificationService.notifySeller(2, "");

        verify(notificationDao).notifySeller(2, "INFO", "");
    }
}
