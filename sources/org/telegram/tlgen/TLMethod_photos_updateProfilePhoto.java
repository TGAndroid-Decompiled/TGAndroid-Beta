package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_photos_updateProfilePhoto extends TLMethod<TLRPC.TL_photos_photo> {
    public TLRPC.InputUser bot;
    public boolean fallback;
    private int flags;
    public TLRPC.InputPhoto id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(166207545);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.fallback);
        this.flags = flag;
        if (this.bot == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        this.id.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_photos_photo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_photos_photo.TLdeserialize(inputSerializedData, i, z);
    }
}
