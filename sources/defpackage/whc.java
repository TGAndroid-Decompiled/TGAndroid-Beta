package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class whc extends TLObject {
    public static final int a = 0;
    public byte[] tmp_password;
    public int valid_until;

    @Override
    public final String getName() {
        return "account.tmpPassword";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.tmp_password = inputSerializedData.readByteArray(z);
        this.valid_until = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-614138572);
        outputSerializedData.writeByteArray(this.tmp_password);
        outputSerializedData.writeInt32(this.valid_until);
    }
}
