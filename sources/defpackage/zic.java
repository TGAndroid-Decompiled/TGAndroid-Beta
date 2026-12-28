package defpackage;

import org.telegram.tgnet.OutputSerializedData;
public final class zic extends xic {
    public final byte a;

    public zic(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "phoneCallDiscardReasonDisconnect";
            default:
                return "phoneCallDiscardReasonHangup";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-527056480);
                return;
            default:
                outputSerializedData.writeInt32(1471006352);
                return;
        }
    }
}
