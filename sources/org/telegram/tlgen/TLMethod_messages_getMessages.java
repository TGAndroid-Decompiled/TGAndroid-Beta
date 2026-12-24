package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getMessages extends TLMethod<TLRPC.messages_Messages> {
    public ArrayList<TLRPC.InputMessage> id = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1673946374);
        Vector.serialize(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.messages_Messages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }
}
