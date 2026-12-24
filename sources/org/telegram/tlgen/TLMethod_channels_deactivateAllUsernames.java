package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_deactivateAllUsernames extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputChannel channel;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(170155475);
        this.channel.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
