package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_restrictSponsoredMessages extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputChannel channel;
    public boolean restricted;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1696000743);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.restricted);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
