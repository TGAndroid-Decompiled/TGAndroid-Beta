package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getNfts extends TLMethod<TL_wallet.nftItems> {
    public int limit;
    public String offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1944915036);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_wallet.nftItems deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.nftItems.TLdeserialize(inputSerializedData, i, z);
    }
}
