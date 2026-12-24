package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getPreparedInlineMessage extends TLMethod<TLRPC.TL_messages_preparedInlineMessage> {
    public TLRPC.InputUser bot;
    public String id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2055291464);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.id);
    }

    @Override
    public TLRPC.TL_messages_preparedInlineMessage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_preparedInlineMessage.TLdeserialize(inputSerializedData, i, z);
    }
}
