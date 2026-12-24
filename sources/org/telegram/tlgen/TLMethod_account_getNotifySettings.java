package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_getNotifySettings extends TLMethod<TLRPC.PeerNotifySettings> {
    public TLRPC.InputNotifyPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(313765169);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.PeerNotifySettings deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.PeerNotifySettings.TLdeserialize(inputSerializedData, i, z);
    }
}
