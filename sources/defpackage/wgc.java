package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class wgc extends ugc {
    @Override
    public final String getName() {
        return "notifyChats";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1073230141);
    }
}
