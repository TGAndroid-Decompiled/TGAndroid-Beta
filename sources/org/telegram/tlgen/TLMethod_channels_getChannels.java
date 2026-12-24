package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_channels_getChannels extends TLMethod<TLRPC.messages_Chats> {
    public ArrayList<TLRPC.InputChannel> id = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(176122811);
        Vector.serialize(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.messages_Chats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Chats.TLdeserialize(inputSerializedData, i, z);
    }
}
