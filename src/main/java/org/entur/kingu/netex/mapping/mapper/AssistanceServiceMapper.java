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
package org.entur.kingu.netex.mapping.mapper;

import ma.glasnost.orika.CustomMapper;
import ma.glasnost.orika.MappingContext;
import org.rutebanken.netex.model.AssistanceAvailabilityEnumeration;
import org.rutebanken.netex.model.AssistanceFacilityEnumeration;
import org.rutebanken.netex.model.AssistanceService;
import org.rutebanken.netex.model.ModificationEnumeration;

import java.util.List;

/**
 * The NeTEx getter for assistanceFacilityList creates an empty list, which JAXB writes as an empty
 * element, so the list is set only when it has values.
 */
public class AssistanceServiceMapper extends CustomMapper<AssistanceService, org.entur.kingu.model.AssistanceService> {

    @Override
    public void mapBtoA(org.entur.kingu.model.AssistanceService kinguAssistanceService, AssistanceService netexAssistanceService, MappingContext context) {
        super.mapBtoA(kinguAssistanceService, netexAssistanceService, context);

        netexAssistanceService.setVersion(String.valueOf(kinguAssistanceService.getVersion()));
        netexAssistanceService.setModification(ModificationEnumeration.fromValue(kinguAssistanceService.getModification().value()));

        if (kinguAssistanceService.getAssistanceAvailability() != null) {
            netexAssistanceService.setAssistanceAvailability(
                    AssistanceAvailabilityEnumeration.fromValue(kinguAssistanceService.getAssistanceAvailability().value()));
        }

        List<org.entur.kingu.model.AssistanceFacilityEnumeration> assistanceFacilities = kinguAssistanceService.getAssistanceFacilityList();
        if (assistanceFacilities != null && !assistanceFacilities.isEmpty()) {
            netexAssistanceService.withAssistanceFacilityList(assistanceFacilities.stream()
                    .map(value -> AssistanceFacilityEnumeration.fromValue(value.value()))
                    .toList());
        }
    }
}
