package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class z7d extends TLObject {
    public ArrayList<tub> chats;
    public int flags;
    public ArrayList<h0c> items;
    public long recommendation_id;
    public ArrayList<qzc> users;

    @Override
    public final String getName() {
        return "feed.forYouFeed";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.items = Vector.deserialize(inputSerializedData, new y6d((byte) 9), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.recommendation_id = inputSerializedData.readInt64(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1096716611);
        outputSerializedData.writeInt32(this.flags);
        Vector.serialize(outputSerializedData, this.items);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.recommendation_id);
        }
    }
}
