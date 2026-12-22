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

import jakarta.xml.bind.JAXBElement;
import ma.glasnost.orika.MappingContext;
import ma.glasnost.orika.converter.BidirectionalConverter;
import ma.glasnost.orika.metadata.Type;
import org.entur.kingu.model.AssistanceService;
import org.entur.kingu.model.LocalService;
import org.rutebanken.netex.model.LocalServices_RelStructure;
import org.rutebanken.netex.model.ObjectFactory;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Tiamat stores only assistance services as local services, so other local service types are skipped.
 */
@Component
public class LocalServicesConverter extends BidirectionalConverter<List<LocalService>, LocalServices_RelStructure> {

    private static final ObjectFactory NETEX_OBJECT_FACTORY = new ObjectFactory();

    @Override
    public LocalServices_RelStructure convertTo(List<LocalService> localServices, Type<LocalServices_RelStructure> type, MappingContext mappingContext) {
        if (localServices == null || localServices.isEmpty()) {
            return null;
        }

        List<JAXBElement<?>> netexAssistanceServices = localServices.stream()
                .filter(AssistanceService.class::isInstance)
                .map(localService -> mapperFacade.map(localService, org.rutebanken.netex.model.AssistanceService.class))
                .<JAXBElement<?>>map(NETEX_OBJECT_FACTORY::createAssistanceService)
                .toList();

        if (netexAssistanceServices.isEmpty()) {
            return null;
        }

        return new LocalServices_RelStructure().withLocalServiceRefOrLocalService(netexAssistanceServices);
    }

    @Override
    public List<LocalService> convertFrom(LocalServices_RelStructure localServices, Type<List<LocalService>> type, MappingContext mappingContext) {
        return null;
    }
}
