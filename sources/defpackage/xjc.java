package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class xjc extends TLObject {
    public ArrayList<TLRPC.Chat> chats;
    public int count;
    public ArrayList<wjc> items;
    public String next_offset;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "feed.hiddenChannels";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.items = Vector.deserialize(inputSerializedData, new fjc((byte) 3), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
        this.next_offset = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(173820154);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.items);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        outputSerializedData.writeString(this.next_offset);
    }
}
