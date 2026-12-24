package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_sendConfirmPhoneCode extends TLMethod<TLRPC.auth_SentCode> {
    public String hash;
    public TLRPC.TL_codeSettings settings;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(457157256);
        outputSerializedData.writeString(this.hash);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.auth_SentCode deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, i, z);
    }
}
