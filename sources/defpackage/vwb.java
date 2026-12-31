package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class vwb extends swb {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
    }
}
