package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_account_acceptAuthorization extends TLMethod<TLRPC.Bool> {
    public long bot_id;
    public TLRPC.TL_secureCredentialsEncrypted credentials;
    public String public_key;
    public String scope;
    public ArrayList<TLRPC.TL_secureValueHash> value_hashes = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-202552205);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.scope);
        outputSerializedData.writeString(this.public_key);
        Vector.serialize(outputSerializedData, this.value_hashes);
        this.credentials.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
