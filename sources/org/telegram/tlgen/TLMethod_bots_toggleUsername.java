package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_bots_toggleUsername extends TLMethod<TLRPC.Bool> {
    public boolean active;
    public TLRPC.InputUser bot;
    public String username;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(87861619);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.username);
        outputSerializedData.writeBool(this.active);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
