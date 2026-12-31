package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class xle extends TLMethod {
    public Long allow_paid_stars;
    private int flags;
    public boolean future;
    public boolean past;
    public Long random_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return g8d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.activateStealthMode";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-177486381);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.past);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.future);
        this.flags = flag2;
        if (this.allow_paid_stars != null) {
            z = true;
        } else {
            z = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z);
        this.flags = flag3;
        if (this.random_id == null) {
            z2 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z2);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.allow_paid_stars.longValue());
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.random_id.longValue());
        }
    }
}
