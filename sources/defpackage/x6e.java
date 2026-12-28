package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class x6e extends TLMethod {
    public long allow_paid_stars;
    public int duration;
    public int flags;
    public p5c peer;
    public TL_stars.StarsAmount price;
    public long random_id;
    public String slug;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "payments.sendStarGiftOffer";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1883739327);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
        this.price.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.duration);
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
    }
}
