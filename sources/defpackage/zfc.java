package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class zfc extends yfc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.period = inputSerializedData.readInt32(z);
    }
}
