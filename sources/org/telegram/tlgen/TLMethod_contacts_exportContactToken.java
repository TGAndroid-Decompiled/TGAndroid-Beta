package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_exportContactToken extends TLMethod<TLRPC.TL_exportedContactToken> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-127582169);
    }

    @Override
    public TLRPC.TL_exportedContactToken deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_exportedContactToken.TLdeserialize(inputSerializedData, i, z);
    }
}
