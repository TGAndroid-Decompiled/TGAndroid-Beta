package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getDhConfig extends TLMethod<TLRPC.messages_DhConfig> {
    public int random_length;
    public int version;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(651135312);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeInt32(this.random_length);
    }

    @Override
    public TLRPC.messages_DhConfig deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_DhConfig.TLdeserialize(inputSerializedData, i, z);
    }
}
