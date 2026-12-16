/*
 * Copyright 2014-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.hangar.dbflute.exentity;

/**
 * The entity of MEMBER_ADDRESS.
 * <p>
 * You can implement your original methods here.
 * This class is NOT overrided when re-generating.
 * </p>
 * @author DBFlute(AutoGenerator)
 * @author jflute
 */
public class MemberAddress extends org.docksidestage.hangar.dbflute.bsentity.BsMemberAddress {

    /** Serial version UID. (Default) */
    private static final long serialVersionUID = 1L;

    // ===================================================================================
    //                                                                  ManualGearedCipher
    //                                                                  ==================
    private static boolean _addressEncrypted;

    public static void enableAddressEncrypted() {
        _addressEncrypted = true;
    }

    public static void disableAddressEncrypted() {
        _addressEncrypted = false;
    }

    @Override
    public String getAddress() {
        String address = super.getAddress();
        if (_addressEncrypted) {
            if (address.equals("sea_ango")) {
                return "land_futsuu";
            } else {
                return address;
            }
        } else {
            return address;
        }
    }

    @Override
    public void setAddress(String address) {
        if (_addressEncrypted) {
            super.setAddress("sea_ango");
        } else {
            super.setAddress(address);
        }
    }
}
