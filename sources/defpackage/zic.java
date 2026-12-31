package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zic extends qic {
    @Override
    public final String getName() {
        return "inputMessagesFilterRoundVoice";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2054952868);
    }
}
