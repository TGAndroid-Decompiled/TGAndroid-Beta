package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class yld extends TLObject {
    public String confirm_text;

    @Override
    public final String getName() {
        return "messages.checkedHistoryImportPeer";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.confirm_text = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1571952873);
        outputSerializedData.writeString(this.confirm_text);
    }
}
