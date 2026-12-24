package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getPeerProfileColors extends TLMethod<TLRPC.help_PeerColors> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1412453891);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.help_PeerColors deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_PeerColors.TLdeserialize(inputSerializedData, i, z);
    }
}
