package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class y9c extends r9c {
    public myb address;
    public int flags;
    public lyb geo;

    @Override
    public final String getName() {
        return "mediaAreaGeoPoint";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-565420653 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.address = (myb) TLObject.TLdeserialize("geoPointAddress", tLObject, inputSerializedData, readInt32, z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-891992787);
        outputSerializedData.writeInt32(this.flags);
        this.coordinates.serializeToStream(outputSerializedData);
        this.geo.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.address.serializeToStream(outputSerializedData);
        }
    }
}
