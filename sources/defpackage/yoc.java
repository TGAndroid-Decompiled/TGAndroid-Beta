package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class yoc extends xoc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = toe.a(inputSerializedData.readString(z));
        this.option = inputSerializedData.readByteArray(z);
    }
}
