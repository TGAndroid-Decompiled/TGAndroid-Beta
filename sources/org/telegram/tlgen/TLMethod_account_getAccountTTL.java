package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_getAccountTTL extends TLMethod<TLRPC.TL_accountDaysTTL> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(150761757);
    }

    @Override
    public TLRPC.TL_accountDaysTTL deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_accountDaysTTL.TLdeserialize(inputSerializedData, i, z);
    }
}
