package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_readMessageContents extends TLMethod<TLRPC.TL_messages_affectedMessages> {
    public ArrayList<Integer> id = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(916930423);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.TL_messages_affectedMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
