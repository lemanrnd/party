package com.pia.orbitant.partymanagement.event;

import com.pia.orbitant.partymanagement.event.individual.*;
import com.pia.orbitant.partymanagement.event.organization.*;

import java.time.OffsetDateTime;
import java.util.UUID;

public interface EventCreator {

    static IndividualAttributeValueChangeEvent createIndividualAttributeValueChangeEvent() {
        IndividualAttributeValueChangeEvent individualAttributeValueChangeEvent =
                new IndividualAttributeValueChangeEvent();
        individualAttributeValueChangeEvent.setEventType(IndividualAttributeValueChangeEvent.class.getSimpleName());
        individualAttributeValueChangeEvent.setEventTime(OffsetDateTime.now());
        return individualAttributeValueChangeEvent;
    }

    static IndividualCreateEvent createIndividualCreateEvent() {
        IndividualCreateEvent individualCreateEvent = new IndividualCreateEvent();
        individualCreateEvent.setId(UUID.randomUUID().toString());
        individualCreateEvent.setEventType(IndividualCreateEvent.class.getSimpleName());
        individualCreateEvent.setEventTime(OffsetDateTime.now());
        return individualCreateEvent;
    }

    static IndividualDeleteEvent createIndividualDeleteEvent() {
        IndividualDeleteEvent individualDeleteEvent = new IndividualDeleteEvent();
        individualDeleteEvent.setId(UUID.randomUUID().toString());
        individualDeleteEvent.setEventType(IndividualDeleteEvent.class.getSimpleName());
        individualDeleteEvent.setEventTime(OffsetDateTime.now());
        return individualDeleteEvent;
    }

    static IndividualStateChangeEvent createIndividualStateChangeEvent() {
        IndividualStateChangeEvent individualStateChangeEvent = new IndividualStateChangeEvent();
        individualStateChangeEvent.setId(UUID.randomUUID().toString());
        individualStateChangeEvent.setEventType(IndividualStateChangeEvent.class.getSimpleName());
        individualStateChangeEvent.setEventTime(OffsetDateTime.now());
        return individualStateChangeEvent;
    }

    static IndividualListEvent createIndividualListEvent() {
        IndividualListEvent individualListEvent = new IndividualListEvent();
        individualListEvent.setId(UUID.randomUUID().toString());
        individualListEvent.setEventType(IndividualListEvent.class.getSimpleName());
        individualListEvent.setEventTime(OffsetDateTime.now());
        return individualListEvent;
    }

    static IndividualRetrieveEvent createIndividualRetrieveEvent() {
        IndividualRetrieveEvent individualRetrieveEvent = new IndividualRetrieveEvent();
        individualRetrieveEvent.setId(UUID.randomUUID().toString());
        individualRetrieveEvent.setEventType(IndividualRetrieveEvent.class.getSimpleName());
        individualRetrieveEvent.setEventTime(OffsetDateTime.now());
        return individualRetrieveEvent;
    }

    static OrganizationAttributeValueChangeEvent
    createOrganizationAttributeValueChangeEvent() {
        OrganizationAttributeValueChangeEvent organizationAttributeValueChangeEvent =
                new OrganizationAttributeValueChangeEvent();
        organizationAttributeValueChangeEvent.setEventType(OrganizationAttributeValueChangeEvent.class.getSimpleName());
        organizationAttributeValueChangeEvent.setEventTime(OffsetDateTime.now());
        return organizationAttributeValueChangeEvent;
    }

    static OrganizationCreateEvent createOrganizationCreateEvent() {
        OrganizationCreateEvent organizationCreateEvent = new OrganizationCreateEvent();
        organizationCreateEvent.setId(UUID.randomUUID().toString());
        organizationCreateEvent.setEventType(OrganizationCreateEvent.class.getSimpleName());
        organizationCreateEvent.setEventTime(OffsetDateTime.now());
        return organizationCreateEvent;
    }

    static OrganizationDeleteEvent createOrganizationDeleteEvent() {
        OrganizationDeleteEvent organizationDeleteEvent = new OrganizationDeleteEvent();
        organizationDeleteEvent.setId(UUID.randomUUID().toString());
        organizationDeleteEvent.setEventType(OrganizationDeleteEvent.class.getSimpleName());
        organizationDeleteEvent.setEventTime(OffsetDateTime.now());
        return organizationDeleteEvent;
    }

    static OrganizationStateChangeEvent createOrganizationStateChangeEvent() {
        OrganizationStateChangeEvent organizationStateChangeEvent = new OrganizationStateChangeEvent();
        organizationStateChangeEvent.setId(UUID.randomUUID().toString());
        organizationStateChangeEvent.setEventType(OrganizationStateChangeEvent.class.getSimpleName());
        organizationStateChangeEvent.setEventTime(OffsetDateTime.now());
        return organizationStateChangeEvent;
    }

    static OrganizationListEvent createOrganizationListEvent() {
        OrganizationListEvent organizationListEvent = new OrganizationListEvent();
        organizationListEvent.setId(UUID.randomUUID().toString());
        organizationListEvent.setEventType(OrganizationListEvent.class.getSimpleName());
        organizationListEvent.setEventTime(OffsetDateTime.now());
        return organizationListEvent;
    }

    static OrganizationRetrieveEvent createOrganizationRetrieveEvent() {
        OrganizationRetrieveEvent organizationRetrieveEvent = new OrganizationRetrieveEvent();
        organizationRetrieveEvent.setId(UUID.randomUUID().toString());
        organizationRetrieveEvent.setEventType(OrganizationRetrieveEvent.class.getSimpleName());
        organizationRetrieveEvent.setEventTime(OffsetDateTime.now());
        return organizationRetrieveEvent;
    }
}
