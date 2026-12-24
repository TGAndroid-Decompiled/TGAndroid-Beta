package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_deleteMessages extends TLMethod<TLRPC.TL_messages_affectedMessages> {
    private int flags;
    public ArrayList<Integer> id = new ArrayList<>();
    public boolean revoke;

    public static TLMethod_messages_deleteMessages TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLMethod_messages_deleteMessages tLMethod_messages_deleteMessages;
        if (-443640366 != i) {
            tLMethod_messages_deleteMessages = null;
        } else {
            tLMethod_messages_deleteMessages = new TLMethod_messages_deleteMessages();
        }
        return (TLMethod_messages_deleteMessages) TLObject.TLdeserialize(TLMethod_messages_deleteMessages.class, tLMethod_messages_deleteMessages, inputSerializedData, i, z);
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.revoke = TLObject.hasFlag(readInt32, 1);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-443640366);
        int flag = TLObject.setFlag(this.flags, 1, this.revoke);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.TL_messages_affectedMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_affectedMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
