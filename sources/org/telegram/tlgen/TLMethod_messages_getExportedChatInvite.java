package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getExportedChatInvite extends TLMethod<TLRPC.messages_ExportedChatInvite> {
    public String link;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1937010524);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.link);
    }

    @Override
    public TLRPC.messages_ExportedChatInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
