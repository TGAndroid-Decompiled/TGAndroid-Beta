package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_checkChatInvite extends TLMethod<TLRPC.ChatInvite> {
    public String hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1051570619);
        outputSerializedData.writeString(this.hash);
    }

    @Override
    public TLRPC.ChatInvite deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ChatInvite.TLdeserialize(inputSerializedData, i, z);
    }
}
