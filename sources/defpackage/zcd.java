package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zcd extends ycd {
    public ArrayList<tub> chats;
    public ArrayList<TLRPC.Message> messages;
    public ArrayList<blc> quick_replies;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "messages.quickReplies";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.quick_replies = Vector.deserialize(inputSerializedData, new vsc((byte) 5), z);
        this.messages = Vector.deserialize(inputSerializedData, new wbe((byte) 23), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-963811691);
        Vector.serialize(outputSerializedData, this.quick_replies);
        Vector.serialize(outputSerializedData, this.messages);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
