package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_getGroupCallStreamChannels extends TLMethod<TL_phone.groupCallStreamChannels> {
    public TLRPC.InputGroupCall call;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(447879488);
        this.call.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_phone.groupCallStreamChannels deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupCallStreamChannels.TLdeserialize(inputSerializedData, i, z);
    }
}
