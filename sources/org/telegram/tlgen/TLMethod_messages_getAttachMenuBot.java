package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getAttachMenuBot extends TLMethod<TLRPC.TL_attachMenuBotsBot> {
    public TLRPC.InputUser bot;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1998676370);
        this.bot.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_attachMenuBotsBot deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_attachMenuBotsBot.TLdeserialize(inputSerializedData, i, z);
    }
}
