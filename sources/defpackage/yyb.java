package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class yyb extends xyb {
    public final byte a;

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "emailVerifyPurposeLoginChange";
            default:
                return "emailVerifyPurposePassport";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1383932651);
                return;
            default:
                outputSerializedData.writeInt32(-1141565819);
                return;
        }
    }
}
