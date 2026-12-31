package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class ysb extends wsb {
    @Override
    public final String getName() {
        return "chatPhotoEmpty";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(935395612);
    }
}
