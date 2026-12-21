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

package org.entur.kingu.netex.mapping.converter;

import ma.glasnost.orika.MappingContext;
import ma.glasnost.orika.converter.BidirectionalConverter;
import ma.glasnost.orika.metadata.Type;
import org.entur.kingu.model.SiteFacilitySet;
import org.rutebanken.netex.model.SiteFacilitySets_RelStructure;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
public class FacilitiesConverter extends BidirectionalConverter<Set<SiteFacilitySet>, SiteFacilitySets_RelStructure> {

    @Override
    public SiteFacilitySets_RelStructure convertTo(Set<SiteFacilitySet> facilities, Type<SiteFacilitySets_RelStructure> type, MappingContext mappingContext) {
        if (facilities == null || facilities.isEmpty()) {
            return null;
        }

        List<org.rutebanken.netex.model.SiteFacilitySet> netexFacilities = facilities.stream()
                .filter(FacilitiesConverter::containsData)
                .map(facility -> mapperFacade.map(facility, org.rutebanken.netex.model.SiteFacilitySet.class))
                .toList();

        if (netexFacilities.isEmpty()) {
            return null;
        }

        return new SiteFacilitySets_RelStructure().withSiteFacilitySetRefOrSiteFacilitySet(netexFacilities.toArray());
    }

    @Override
    public Set<SiteFacilitySet> convertFrom(SiteFacilitySets_RelStructure siteFacilitySets, Type<Set<SiteFacilitySet>> type, MappingContext mappingContext) {
        return null;
    }

    private static boolean containsData(SiteFacilitySet facility) {
        return isNotEmpty(facility.getMobilityFacilityList())
                || isNotEmpty(facility.getPassengerInformationFacilityList())
                || isNotEmpty(facility.getPassengerInformationEquipmentList());
    }

    private static boolean isNotEmpty(List<?> list) {
        return list != null && !list.isEmpty();
    }
}
