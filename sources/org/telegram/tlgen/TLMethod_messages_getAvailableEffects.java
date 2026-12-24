package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getAvailableEffects extends TLMethod<TLRPC.messages_AvailableEffects> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-559805895);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.messages_AvailableEffects deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_AvailableEffects.TLdeserialize(inputSerializedData, i, z);
    }
}
