package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getTransactionsByMsgHash extends TLMethod<TL_wallet.walletTransactions> {
    public ArrayList<String> msg_hash = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1497663139);
        Vector.serializeString(outputSerializedData, this.msg_hash);
    }

    @Override
    public TL_wallet.walletTransactions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletTransactions.TLdeserialize(inputSerializedData, i, z);
    }
}
