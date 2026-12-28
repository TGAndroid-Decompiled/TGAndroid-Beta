package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class xgd extends wgd {
    @Override
    public final String getName() {
        return "photos.photos";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photos = Vector.deserialize(inputSerializedData, new vce((byte) 3), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1916114267);
        Vector.serialize(outputSerializedData, this.photos);
        Vector.serialize(outputSerializedData, this.users);
    }
}
