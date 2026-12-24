package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_photos_uploadProfilePhoto extends TLMethod<TLRPC.TL_photos_photo> {
    public TLRPC.InputUser bot;
    public boolean fallback;
    public TLRPC.InputFile file;
    public int flags;
    public TLRPC.InputFile video;
    public TLRPC.VideoSize video_emoji_markup;
    public double video_start_ts;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(59286453);
        int flag = TLObject.setFlag(this.flags, 8, this.fallback);
        this.flags = flag;
        boolean z4 = false;
        if (this.bot != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 32, z);
        this.flags = flag2;
        if (this.file != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z2);
        this.flags = flag3;
        if (this.video != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 2, z3);
        this.flags = flag4;
        if (this.video_emoji_markup != null) {
            z4 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z4);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.TL_photos_photo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_photos_photo.TLdeserialize(inputSerializedData, i, z);
    }
}
