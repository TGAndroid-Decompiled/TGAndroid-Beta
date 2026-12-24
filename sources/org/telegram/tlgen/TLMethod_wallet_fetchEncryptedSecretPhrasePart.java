package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_fetchEncryptedSecretPhrasePart extends TLMethod<TL_wallet.encryptedSecretPhrasePart> {
    public byte[] public_key;
    public String token;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-180804145);
        outputSerializedData.writeString(this.token);
        outputSerializedData.writeByteArray(this.public_key);
    }

    @Override
    public TL_wallet.encryptedSecretPhrasePart deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.encryptedSecretPhrasePart.TLdeserialize(inputSerializedData, i, z);
    }
}
