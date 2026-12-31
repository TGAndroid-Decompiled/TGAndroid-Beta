package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class xqc extends qqc {
    @Override
    public final String getName() {
        return "reactionPaid";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1379771627);
    }
}
