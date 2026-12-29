package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z5c extends y5c {
    public final byte a;

    public z5c(byte b) {
        this.a = b;
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "inputDocument";
            default:
                return "inputDocumentEmpty";
        }
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.id = inputSerializedData.readInt64(z);
                this.access_hash = inputSerializedData.readInt64(z);
                this.file_reference = inputSerializedData.readByteArray(z);
                return;
            default:
                super.readParams(inputSerializedData, z);
                return;
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(448771445);
                outputSerializedData.writeInt64(this.id);
                outputSerializedData.writeInt64(this.access_hash);
                outputSerializedData.writeByteArray(this.file_reference);
                return;
            default:
                outputSerializedData.writeInt32(1928391342);
                return;
        }
    }
}
