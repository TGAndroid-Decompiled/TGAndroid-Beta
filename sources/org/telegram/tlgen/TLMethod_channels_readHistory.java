package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_readHistory extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputChannel channel;
    public int max_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-871347913);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.max_id);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
