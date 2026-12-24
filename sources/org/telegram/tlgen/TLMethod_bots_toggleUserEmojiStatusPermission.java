package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_bots_toggleUserEmojiStatusPermission extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputUser bot;
    public boolean enabled;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(115237778);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.enabled);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
