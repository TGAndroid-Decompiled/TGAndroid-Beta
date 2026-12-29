package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ybe extends TLMethod {
    public int limit;
    public long max_id;
    public int offset;
    public sbc user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qjd qjdVar;
        if (i != -1916114267) {
            if (i != 352657236) {
                qjdVar = null;
            } else {
                qjdVar = new qjd();
            }
        } else {
            qjdVar = new qjd();
        }
        return (qjd) TLObject.TLdeserialize("photos.Photos", qjdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "photos.getUserPhotos";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1848823128);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt32(this.limit);
    }
}
