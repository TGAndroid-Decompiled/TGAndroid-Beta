package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class zdc extends ydc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.wallpaper = s1d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
