package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class zke extends TLMethod {
    public int limit;
    public long max_id;
    public int offset;
    public w7c user_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ksd ksdVar;
        if (i != -1916114267) {
            if (i != 352657236) {
                ksdVar = null;
            } else {
                ksdVar = new ksd();
            }
        } else {
            ksdVar = new ksd();
        }
        return (ksd) TLObject.TLdeserialize("photos.Photos", ksdVar, inputSerializedData, i, z);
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
