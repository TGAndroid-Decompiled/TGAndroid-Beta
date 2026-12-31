package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wuc extends uuc {
    @Override
    public final String getName() {
        return "sendMessageChooseContactAction";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1653390447);
    }
}
