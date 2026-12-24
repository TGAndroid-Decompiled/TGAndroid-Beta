package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_toggleGroupCallRecord extends TLMethod<TLRPC.Updates> {
    public TLRPC.InputGroupCall call;
    public int flags;
    public boolean start;
    public String title;
    public boolean video;
    public boolean video_portrait;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-248985848);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.start);
        this.flags = flag;
        if (this.title == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.video_portrait);
        }
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
