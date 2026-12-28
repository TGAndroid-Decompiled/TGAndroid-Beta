package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yxc extends zsc {
    public r5d sent_code;

    @Override
    public final String getName() {
        return "updateSentPhoneCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sent_code = r5d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1347068303);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
