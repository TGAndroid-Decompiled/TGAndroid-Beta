package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_createBusinessChatLink extends TLMethod<TL_account.TL_businessChatLink> {
    public TL_account.TL_inputBusinessChatLink link;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2007898482);
        this.link.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.TL_businessChatLink deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
    }
}
