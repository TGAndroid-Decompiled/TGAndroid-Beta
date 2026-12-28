package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class x3d extends v3d {
    @Override
    public final String getName() {
        return "account.resetPasswordOk";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-383330754);
    }
}
