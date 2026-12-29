package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class z2c extends y2c {
    @Override
    public final String getName() {
        return "feedItemInterestCategories";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1810307195);
    }
}
