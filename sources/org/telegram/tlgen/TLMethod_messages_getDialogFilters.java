package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getDialogFilters extends TLMethod<TLRPC.TL_messages_dialogFilters> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-271283063);
    }

    @Override
    public TLRPC.TL_messages_dialogFilters deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_dialogFilters.TLdeserialize(inputSerializedData, i, z);
    }
}
