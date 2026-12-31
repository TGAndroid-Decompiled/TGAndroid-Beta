package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class w5d extends a2d {
    public long channel_id;
    private int flags;
    public ArrayList<Integer> messages;
    public boolean pinned;
    public int pts;
    public int pts_count;

    @Override
    public final String getName() {
        return "updatePinnedChannelMessages";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pinned = TLObject.hasFlag(readInt32, 1);
        this.channel_id = inputSerializedData.readInt64(z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1538885128);
        int flag = TLObject.setFlag(this.flags, 1, this.pinned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.channel_id);
        Vector.serializeInt(outputSerializedData, this.messages);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
