package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xwc extends TLMethod {
    public boolean auto_code_entry;
    public p2c email_verification;
    private int flags;
    public String phone_code;
    public String phone_code_hash;
    public String phone_number;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.signIn";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1923962543);
        int flag = TLObject.setFlag(this.flags, 4, this.auto_code_entry);
        this.flags = flag;
        boolean z2 = false;
        if (this.phone_code != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.email_verification != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.phone_code);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.email_verification.serializeToStream(outputSerializedData);
        }
    }
}
