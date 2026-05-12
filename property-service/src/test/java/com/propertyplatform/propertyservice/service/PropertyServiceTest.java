package com.propertyplatform.propertyservice.service;

import com.propertyplatform.propertyservice.entity.Property;
import com.propertyplatform.propertyservice.repository.PropertyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PropertyServiceTest {

    @Mock
    private PropertyRepository propertyRepository;

    @InjectMocks
    private PropertyService propertyService;

    private Property testProperty;

    @BeforeEach
    void setUp() {
        testProperty = new Property();
        testProperty.setId(1L);
        testProperty.setTitle("Test Property");
        testProperty.setDescription("A beautiful test property");
        testProperty.setPrice(BigDecimal.valueOf(250000));
        testProperty.setCity("New York");
        testProperty.setPropertyType("HOUSE");
        testProperty.setBedrooms(3);
        testProperty.setImageUrl("https://example.com/property.jpg");
        testProperty.setAgentName("Test Agent");
        testProperty.setAgentEmail("agent@example.com");
        testProperty.setStatus("ACTIVE");
    }

    @Test
    void createPropertySetsActiveStatusAndSaves() {
        testProperty.setStatus(null);
        when(propertyRepository.save(any(Property.class))).thenReturn(testProperty);

        Property createdProperty = propertyService.createProperty(testProperty);

        assertNotNull(createdProperty);
        assertEquals("ACTIVE", createdProperty.getStatus());
        assertEquals("Test Property", createdProperty.getTitle());
        verify(propertyRepository, times(1)).save(testProperty);
    }

    @Test
    void getPropertyByIdReturnsPropertyWhenFound() {
        when(propertyRepository.findById(1L)).thenReturn(Optional.of(testProperty));

        Optional<Property> result = propertyService.getPropertyById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Property", result.get().getTitle());
        verify(propertyRepository, times(1)).findById(1L);
    }

    @Test
    void getPropertyByIdReturnsEmptyWhenNotFound() {
        when(propertyRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Property> result = propertyService.getPropertyById(999L);

        assertTrue(result.isEmpty());
        verify(propertyRepository, times(1)).findById(999L);
    }

    @Test
    void updatePropertyUpdatesExistingProperty() {
        Property update = new Property();
        update.setTitle("Updated Property");
        update.setDescription("Updated description");
        update.setPrice(BigDecimal.valueOf(280000));
        update.setCity("Boston");
        update.setPropertyType("APARTMENT");
        update.setBedrooms(2);
        update.setImageUrl("https://example.com/updated.jpg");
        update.setAgentName("Updated Agent");
        update.setAgentEmail("updated@example.com");

        when(propertyRepository.findById(1L)).thenReturn(Optional.of(testProperty));
        when(propertyRepository.save(any(Property.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Property updated = propertyService.updateProperty(1L, update);

        assertNotNull(updated);
        assertEquals("Updated Property", updated.getTitle());
        assertEquals(BigDecimal.valueOf(280000), updated.getPrice());
        assertEquals("Boston", updated.getCity());
        verify(propertyRepository, times(1)).save(testProperty);
    }

    @Test
    void updatePropertyReturnsNullWhenNotFound() {
        when(propertyRepository.findById(999L)).thenReturn(Optional.empty());

        Property updated = propertyService.updateProperty(999L, testProperty);

        assertNull(updated);
        verify(propertyRepository, never()).save(any(Property.class));
    }

    @Test
    void deletePropertySoftDeletesExistingProperty() {
        when(propertyRepository.findById(1L)).thenReturn(Optional.of(testProperty));
        when(propertyRepository.save(any(Property.class))).thenReturn(testProperty);

        boolean deleted = propertyService.deleteProperty(1L);

        assertTrue(deleted);
        assertEquals("DELETED", testProperty.getStatus());
        verify(propertyRepository, times(1)).save(testProperty);
    }

    @Test
    void deletePropertyReturnsFalseWhenNotFound() {
        when(propertyRepository.findById(999L)).thenReturn(Optional.empty());

        boolean deleted = propertyService.deleteProperty(999L);

        assertFalse(deleted);
        verify(propertyRepository, never()).save(any(Property.class));
    }

    @Test
    void getAllPropertiesReturnsOnlyActivePropertiesFromRepository() {
        when(propertyRepository.findByStatus("ACTIVE")).thenReturn(List.of(testProperty));

        List<Property> properties = propertyService.getAllProperties();

        assertEquals(1, properties.size());
        assertEquals("ACTIVE", properties.get(0).getStatus());
        verify(propertyRepository, times(1)).findByStatus("ACTIVE");
    }

    @Test
    void searchPropertiesDelegatesToRepository() {
        when(propertyRepository.searchProperties("New York", "HOUSE",
                BigDecimal.valueOf(100000), BigDecimal.valueOf(300000), 3))
                .thenReturn(List.of(testProperty));

        List<Property> results = propertyService.searchProperties(
                "New York", "HOUSE", BigDecimal.valueOf(100000), BigDecimal.valueOf(300000), 3);

        assertEquals(1, results.size());
        assertEquals("New York", results.get(0).getCity());
        verify(propertyRepository, times(1)).searchProperties(
                "New York", "HOUSE", BigDecimal.valueOf(100000), BigDecimal.valueOf(300000), 3);
    }

    @Test
    void countActivePropertiesReturnsActiveCount() {
        when(propertyRepository.findByStatus("ACTIVE")).thenReturn(List.of(testProperty));

        long count = propertyService.countActiveProperties();

        assertEquals(1L, count);
        verify(propertyRepository, times(1)).findByStatus("ACTIVE");
    }
}
