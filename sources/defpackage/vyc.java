package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class vyc extends uyc {
    public final byte a;

    public vyc(byte b) {
        this.a = b;
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2147483633);
                this.flags = readInt32;
                this.refund = TLObject.hasFlag(readInt32, 8);
                this.id = inputSerializedData.readString(z);
                this.amount = zbi.b(inputSerializedData.readInt64(z));
                this.date = inputSerializedData.readInt32(z);
                this.peer = lyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.description = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                aci.a(this);
                return;
            default:
                int readInt322 = inputSerializedData.readInt32(z) & (-2147483521);
                this.flags = readInt322;
                this.refund = TLObject.hasFlag(readInt322, 8);
                this.pending = TLObject.hasFlag(this.flags, 16);
                this.failed = TLObject.hasFlag(this.flags, 64);
                this.id = inputSerializedData.readString(z);
                this.amount = zbi.b(inputSerializedData.readInt64(z));
                this.date = inputSerializedData.readInt32(z);
                this.peer = lyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.description = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.photo = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.transaction_date = inputSerializedData.readInt32(z);
                    this.transaction_url = inputSerializedData.readString(z);
                }
                aci.a(this);
                return;
        }
    }
}
