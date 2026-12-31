package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class z9c extends y9c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = s9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
