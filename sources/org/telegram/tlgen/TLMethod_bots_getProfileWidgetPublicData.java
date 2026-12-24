package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_bots_getProfileWidgetPublicData extends TLMethod<TLRPC.messages_WidgetPublicData> {
    public TLRPC.InputUser bot;
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1923143539);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_WidgetPublicData deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_WidgetPublicData.TLdeserialize(inputSerializedData, i, z);
    }
}
