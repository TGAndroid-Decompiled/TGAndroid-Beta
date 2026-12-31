package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class x6d extends a2d {
    @Override
    public final String getName() {
        return "updateSavedReactionTags";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(969307186);
    }
}
