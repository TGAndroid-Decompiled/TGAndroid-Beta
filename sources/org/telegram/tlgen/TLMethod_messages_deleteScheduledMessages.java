package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_deleteScheduledMessages extends TLMethod<TLRPC.Updates> {
    public ArrayList<Integer> id = new ArrayList<>();
    public TLRPC.InputPeer peer;

    public static TLMethod_messages_deleteScheduledMessages TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLMethod_messages_deleteScheduledMessages tLMethod_messages_deleteScheduledMessages;
        if (1504586518 != i) {
            tLMethod_messages_deleteScheduledMessages = null;
        } else {
            tLMethod_messages_deleteScheduledMessages = new TLMethod_messages_deleteScheduledMessages();
        }
        return (TLMethod_messages_deleteScheduledMessages) TLObject.TLdeserialize(TLMethod_messages_deleteScheduledMessages.class, tLMethod_messages_deleteScheduledMessages, inputSerializedData, i, z);
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.InputPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.id = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1504586518);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
