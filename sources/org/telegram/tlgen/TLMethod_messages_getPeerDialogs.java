package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getPeerDialogs extends TLMethod<TLRPC.TL_messages_peerDialogs> {
    public ArrayList<TLRPC.InputDialogPeer> peers = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-462373635);
        Vector.serialize(outputSerializedData, this.peers);
    }

    @Override
    public TLRPC.TL_messages_peerDialogs deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_peerDialogs.TLdeserialize(inputSerializedData, i, z);
    }
}
