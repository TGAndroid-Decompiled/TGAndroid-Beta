package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class zoc extends xoc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.option = inputSerializedData.readByteArray(z);
    }
}
