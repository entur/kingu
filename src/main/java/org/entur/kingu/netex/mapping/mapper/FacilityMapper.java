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
import org.rutebanken.netex.model.MobilityFacilityEnumeration;
import org.rutebanken.netex.model.ModificationEnumeration;
import org.rutebanken.netex.model.PassengerInformationEquipmentEnumeration;
import org.rutebanken.netex.model.PassengerInformationFacilityEnumeration;
import org.rutebanken.netex.model.SiteFacilitySet;

import java.util.List;

public class FacilityMapper extends CustomMapper<SiteFacilitySet, org.entur.kingu.model.SiteFacilitySet> {

    @Override
    public void mapBtoA(org.entur.kingu.model.SiteFacilitySet kinguSiteFacilitySet, SiteFacilitySet netexSiteFacilitySet, MappingContext context) {
        super.mapBtoA(kinguSiteFacilitySet, netexSiteFacilitySet, context);

        netexSiteFacilitySet.setVersion(String.valueOf(kinguSiteFacilitySet.getVersion()));
        netexSiteFacilitySet.setModification(ModificationEnumeration.fromValue(kinguSiteFacilitySet.getModification().value()));

        List<org.entur.kingu.model.MobilityFacilityEnumeration> mobilityFacilities = kinguSiteFacilitySet.getMobilityFacilityList();
        if (mobilityFacilities != null && !mobilityFacilities.isEmpty()) {
            netexSiteFacilitySet.withMobilityFacilityList(mobilityFacilities.stream()
                    .map(value -> MobilityFacilityEnumeration.fromValue(value.value()))
                    .toList());
        }

        List<org.entur.kingu.model.PassengerInformationEquipmentEnumeration> passengerInformationEquipment = kinguSiteFacilitySet.getPassengerInformationEquipmentList();
        if (passengerInformationEquipment != null && !passengerInformationEquipment.isEmpty()) {
            netexSiteFacilitySet.withPassengerInformationEquipmentList(passengerInformationEquipment.stream()
                    .map(value -> PassengerInformationEquipmentEnumeration.fromValue(value.value()))
                    .toList());
        }

        List<org.entur.kingu.model.PassengerInformationFacilityEnumeration> passengerInformationFacilities = kinguSiteFacilitySet.getPassengerInformationFacilityList();
        if (passengerInformationFacilities != null && !passengerInformationFacilities.isEmpty()) {
            netexSiteFacilitySet.withPassengerInformationFacilityList(passengerInformationFacilities.stream()
                    .map(value -> PassengerInformationFacilityEnumeration.fromValue(value.value()))
                    .toList());
        }
    }
}
