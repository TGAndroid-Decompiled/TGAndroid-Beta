package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class wkd extends vkd {
    public ArrayList<TLRPC.ForumTopic> topics;

    @Override
    public final String getName() {
        return "updates.channelDifference";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.isFinal = TLObject.hasFlag(readInt32, 1);
        this.pts = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.timeout = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.topics = Vector.deserialize(inputSerializedData, new u9d((byte) 23), z);
        }
        this.new_messages = Vector.deserialize(inputSerializedData, new nfe((byte) 22), z);
        this.other_updates = Vector.deserialize(inputSerializedData, new wxc((byte) 5), z);
        this.chats = Vector.deserialize(inputSerializedData, new nfe((byte) 12), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-761405123);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.isFinal);
        this.flags = flag;
        if (this.topics == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 4, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.pts);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.timeout);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.topics);
        }
        Vector.serialize(outputSerializedData, this.new_messages);
        Vector.serialize(outputSerializedData, this.other_updates);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
