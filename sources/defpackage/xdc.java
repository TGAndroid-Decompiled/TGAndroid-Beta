package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class xdc extends wdc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.theme = lzh.a(inputSerializedData.readString(z));
    }
}
