package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zhc extends xhc {
    @Override
    public final String getName() {
        return "account.wallPapersNotModified";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(471437699);
    }
}
