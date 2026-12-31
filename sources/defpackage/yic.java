package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class yic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterPoll";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-97793782);
    }
}
