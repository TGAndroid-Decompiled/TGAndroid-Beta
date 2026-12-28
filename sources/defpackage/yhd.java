package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class yhd extends xhd {
    public static final int constructor = 1507299269;

    @Override
    public String getName() {
        return "stories.storyViewsList";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.views_count = inputSerializedData.readInt32(z);
        this.forwards_count = inputSerializedData.readInt32(z);
        this.reactions_count = inputSerializedData.readInt32(z);
        this.views = Vector.deserialize(inputSerializedData, new vce((byte) 22), z);
        this.chats = Vector.deserialize(inputSerializedData, new wbe((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1507299269);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.count);
        outputSerializedData.writeInt32(this.views_count);
        outputSerializedData.writeInt32(this.forwards_count);
        outputSerializedData.writeInt32(this.reactions_count);
        Vector.serialize(outputSerializedData, this.views);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
    }
}
