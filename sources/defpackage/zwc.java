package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zwc extends TLMethod {
    public TLRPC.InputUser bot;
    public String lang_code;
    public TLRPC.InputMedia media;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return q1c.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "bots.addPreviewMedia";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(397326170);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.lang_code);
        this.media.serializeToStream(outputSerializedData);
    }
}
