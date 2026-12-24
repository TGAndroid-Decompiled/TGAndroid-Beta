package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_importChatInvite extends TLMethod<TLRPC.ChatInviteJoinResult> {
    public String hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-560905362);
        outputSerializedData.writeString(this.hash);
    }

    @Override
    public TLRPC.ChatInviteJoinResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ChatInviteJoinResult.TLdeserialize(inputSerializedData, i, z);
    }
}
