package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ywc extends TLMethod {
    public boolean auto_code_entry;
    public String first_name;
    private int flags;
    public String last_name;
    public boolean no_joined_notifications;
    public String phone_code_hash;
    public String phone_number;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "auth.signUp";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1429752041);
        int flag = TLObject.setFlag(this.flags, 1, this.no_joined_notifications);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.auto_code_entry);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
    }
}
