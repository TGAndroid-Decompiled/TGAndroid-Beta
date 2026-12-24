package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_setChatWallPaper extends TLMethod<TLRPC.Updates> {
    public int flags;
    public boolean for_both;
    public int id;
    public TLRPC.InputPeer peer;
    public boolean revert;
    public TLRPC.TL_wallPaperSettings settings;
    public TLRPC.InputWallPaper wallpaper;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1879389471);
        int flag = TLObject.setFlag(this.flags, 8, this.for_both);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.revert);
        this.flags = flag2;
        boolean z2 = false;
        if (this.wallpaper != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 1, z);
        this.flags = flag3;
        if (this.settings != null) {
            z2 = true;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.id);
        }
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
