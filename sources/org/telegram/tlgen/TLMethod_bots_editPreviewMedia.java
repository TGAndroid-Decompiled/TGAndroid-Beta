package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public class TLMethod_bots_editPreviewMedia extends TLMethod<TL_bots.botPreviewMedia> {
    public TLRPC.InputUser bot;
    public String lang_code;
    public TLRPC.InputMedia media;
    public TLRPC.InputMedia new_media;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2061148049);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.lang_code);
        this.media.serializeToStream(outputSerializedData);
        this.new_media.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_bots.botPreviewMedia deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_bots.botPreviewMedia.TLdeserialize(inputSerializedData, i, z);
    }
}
