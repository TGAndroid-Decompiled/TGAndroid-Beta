package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public class TLMethod_ephemeral_getWelcomeMessages extends TLMethod<TL_ephemeral.WelcomeMessages> {
    public long hash;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-610614899);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TL_ephemeral.WelcomeMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_ephemeral.WelcomeMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
