package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class vuc extends uuc {
    @Override
    public final String getName() {
        return "sendMessageCancelAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-44119819);
    }
}
