package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_checkHistoryImportPeer extends TLMethod<TLRPC.TL_messages_checkedHistoryImportPeer> {
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1573261059);
        this.peer.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_messages_checkedHistoryImportPeer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_checkedHistoryImportPeer.TLdeserialize(inputSerializedData, i, z);
    }
}
