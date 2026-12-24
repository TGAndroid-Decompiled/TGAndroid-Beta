package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_reportPeer extends TLMethod<TLRPC.Bool> {
    public String message;
    public TLRPC.InputPeer peer;
    public TLRPC.ReportReason reason;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-977650298);
        this.peer.serializeToStream(outputSerializedData);
        this.reason.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.message);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
