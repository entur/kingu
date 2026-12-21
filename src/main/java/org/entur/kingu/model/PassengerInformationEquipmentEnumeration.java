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

public enum PassengerInformationEquipmentEnumeration {
    FARE_INFORMATION("fareInformation"),
    LINE_NETWORK_PLAN("lineNetworkPlan"),
    LINE_TIMETABLE("lineTimetable"),
    INFORMATION_DESK("informationDesk"),
    REAL_TIME_DEPARTURES("realTimeDepartures"),
    OTHER("other");
    private final String value;

    private PassengerInformationEquipmentEnumeration(String v) {
        this.value = v;
    }

    public String value() {
        return this.value;
    }

    public static PassengerInformationEquipmentEnumeration fromValue(String v) {
        for(PassengerInformationEquipmentEnumeration c : values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }

        throw new IllegalArgumentException(v);
    }
}
