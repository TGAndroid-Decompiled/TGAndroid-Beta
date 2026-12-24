package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_bots_getBotRecommendations extends TLMethod<TLRPC.Users> {
    public TLRPC.InputUser bot;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1581840363);
        this.bot.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Users deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Users.TLdeserialize(inputSerializedData, i, z);
    }
}
