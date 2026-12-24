package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getBusinessChatLinks extends TLMethod<TL_account.businessChatLinks> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1869667809);
    }

    @Override
    public TL_account.businessChatLinks deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.businessChatLinks.TLdeserialize(inputSerializedData, i, z);
    }
}
