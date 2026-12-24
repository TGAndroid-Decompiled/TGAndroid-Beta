package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getAuthorizationForm extends TLMethod<TL_account.authorizationForm> {
    public long bot_id;
    public String public_key;
    public String scope;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1456907910);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.scope);
        outputSerializedData.writeString(this.public_key);
    }

    @Override
    public TL_account.authorizationForm deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.authorizationForm.TLdeserialize(inputSerializedData, i, z);
    }
}
