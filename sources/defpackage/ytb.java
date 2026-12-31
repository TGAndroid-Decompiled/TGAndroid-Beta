package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class ytb extends xtb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
    }
}
