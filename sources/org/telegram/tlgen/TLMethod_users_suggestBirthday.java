package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_users_suggestBirthday extends TLMethod<TLRPC.Updates> {
    public TL_account.TL_birthday birthday;
    public TLRPC.InputUser id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-61656206);
        this.id.serializeToStream(outputSerializedData);
        this.birthday.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
