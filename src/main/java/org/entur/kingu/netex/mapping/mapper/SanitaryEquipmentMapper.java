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
import org.rutebanken.netex.model.SanitaryEquipment;
import org.rutebanken.netex.model.SanitaryFacilityEnumeration;

import java.util.List;

/**
 * Writes SanitaryFacilityList only when it has values. The kingu getter initialises a missing list to an
 * empty one, which would otherwise be marshalled as an empty SanitaryFacilityList element.
 */
public class SanitaryEquipmentMapper extends CustomMapper<SanitaryEquipment, org.entur.kingu.model.SanitaryEquipment> {

    @Override
    public void mapBtoA(org.entur.kingu.model.SanitaryEquipment kinguSanitaryEquipment, SanitaryEquipment netexSanitaryEquipment, MappingContext context) {
        super.mapBtoA(kinguSanitaryEquipment, netexSanitaryEquipment, context);

        List<org.entur.kingu.model.SanitaryFacilityEnumeration> sanitaryFacilities = kinguSanitaryEquipment.getSanitaryFacilityList();
        if (!sanitaryFacilities.isEmpty()) {
            netexSanitaryEquipment.withSanitaryFacilityList(sanitaryFacilities.stream()
                    .map(value -> SanitaryFacilityEnumeration.fromValue(value.value()))
                    .toList());
        }
    }
}
