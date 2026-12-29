package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wqc extends lqc {
    @Override
    public final String getName() {
        return "sendMessageRecordVideoAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1584933265);
    }
}
