package org.docksidestage.hangar.dbflute.whitebox.cbean;

import org.dbflute.cbean.result.ListResultBean;
import org.docksidestage.hangar.dbflute.exbhv.MemberAddressBhv;
import org.docksidestage.hangar.dbflute.exentity.MemberAddress;
import org.docksidestage.hangar.unit.UnitContainerTestCase;

/**
 * @author jflute
 */
public class WxManualGearedCipherTest extends UnitContainerTestCase {

    private MemberAddressBhv memberAddressBhv;

    @Override
    public void setUp() throws Exception {
        super.setUp();
        MemberAddress.enableAddressEncrypted();
        adjustExistingAddress();
    }

    private void adjustExistingAddress() {
        MemberAddress address = new MemberAddress();
        memberAddressBhv.varyingQueryUpdate(address, cb -> {
            address.setAddress("sea_ango");
        }, op -> op.allowNonQueryUpdate());
    }

    @Override
    public void tearDown() throws Exception {
        super.tearDown();
        MemberAddress.disableAddressEncrypted();
    }

    public void test_select_simpleInOut() {
        ListResultBean<MemberAddress> memberAddressList = memberAddressBhv.selectList(cb -> {});
        for (MemberAddress memberAddress : memberAddressList) {
            String address = memberAddress.getAddress();
            assertEquals("land_futsuu", address);
        }
    }

    // and it needs to override query-setter of ConditionBean
    // however it cannot use decrypted comparison e.g. LikeSearch
    // so simple only
}
