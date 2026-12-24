package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_signUp extends TLMethod<TLRPC.auth_Authorization> {
    public boolean auto_code_entry;
    public String first_name;
    private int flags;
    public String last_name;
    public boolean no_joined_notifications;
    public String phone_code_hash;
    public String phone_number;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override
    public TLRPC.auth_Authorization deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_Authorization.TLdeserialize(inputSerializedData, i, z);
    }
}
