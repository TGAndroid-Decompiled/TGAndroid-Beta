package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getProofChallenge extends TLMethod<TL_wallet.proofChallenge> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539354775);
    }

    @Override
    public TL_wallet.proofChallenge deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.proofChallenge.TLdeserialize(inputSerializedData, i, z);
    }
}
