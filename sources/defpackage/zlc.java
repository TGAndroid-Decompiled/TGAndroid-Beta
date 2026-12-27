package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class zlc extends ylc {
    public int count;
    private int flags;
    public long hash;
    public boolean premium;
    public ArrayList<TLRPC.StickerSetCovered> sets;
    public ArrayList<Long> unread;

    @Override
    public final String getName() {
        return "messages.featuredStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.premium = TLObject.hasFlag(readInt32, 1);
        this.hash = inputSerializedData.readInt64(z);
        this.count = inputSerializedData.readInt32(z);
        this.sets = Vector.deserialize(inputSerializedData, new fjc((byte) 7), z);
        this.unread = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1103615738);
        int flag = TLObject.setFlag(this.flags, 1, this.premium);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.hash);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.sets);
        Vector.serializeLong(outputSerializedData, this.unread);
    }
}
