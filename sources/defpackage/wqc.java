package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wqc extends qqc {
    @Override
    public final String getName() {
        return "reactionEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2046153753);
    }
}
