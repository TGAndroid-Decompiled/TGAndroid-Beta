package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getSuggestedDialogFilters extends TLMethod<Vector<TLRPC.TL_dialogFilterSuggested>> {
    @Override
    public Vector<TLRPC.TL_dialogFilterSuggested> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new i1c((byte) 6));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1566780372);
    }
}
