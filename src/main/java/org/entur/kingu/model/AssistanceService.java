/*
 * Licensed under the EUPL, Version 1.2 or – as soon they will be approved by
 * the European Commission - subsequent versions of the EUPL (the "Licence");
 * You may not use this work except in compliance with the Licence.
 * You may obtain a copy of the Licence at:
 *
 *   https://joinup.ec.europa.eu/software/page/eupl
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the Licence is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the Licence for the specific language governing permissions and
 * limitations under the Licence.
 */
package org.entur.kingu.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;

import java.util.List;

@Entity
public class AssistanceService extends LocalService {

    @ElementCollection(targetClass = AssistanceFacilityEnumeration.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    protected List<AssistanceFacilityEnumeration> assistanceFacilityList;

    @Enumerated(EnumType.STRING)
    protected AssistanceAvailabilityEnumeration assistanceAvailability;

    public List<AssistanceFacilityEnumeration> getAssistanceFacilityList() {
        return assistanceFacilityList;
    }

    public AssistanceAvailabilityEnumeration getAssistanceAvailability() {
        return assistanceAvailability;
    }

    public void setAssistanceFacilityList(List<AssistanceFacilityEnumeration> assistanceFacilityList) {
        this.assistanceFacilityList = assistanceFacilityList;
    }

    public void setAssistanceAvailability(AssistanceAvailabilityEnumeration assistanceAvailability) {
        this.assistanceAvailability = assistanceAvailability;
    }
}
