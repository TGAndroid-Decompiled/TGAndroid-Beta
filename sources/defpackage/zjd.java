package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class zjd extends TLMethod {
    public byte[] public_key;
    public String token;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (417867063 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (rqc) TLObject.TLdeserialize("wallet.encryptedSecretPhrasePart", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.fetchEncryptedSecretPhrasePart";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-180804145);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeByteArray(this.public_key);
    }
}
