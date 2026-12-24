package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_auth_sendCode extends TLMethod<TLRPC.auth_SentCode> {
    public String api_hash;
    public int api_id;
    public String phone_number;
    public TLRPC.TL_codeSettings settings;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1502141361);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.auth_SentCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
    }
}
