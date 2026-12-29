package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class yfd extends xfd {
    public ArrayList<Integer> dates;
    public long hash;
    public ArrayList<iuc> packs;
    public ArrayList<TLRPC.Document> stickers;

    @Override
    public final String getName() {
        return "messages.recentStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.packs = Vector.deserialize(inputSerializedData, new nfe((byte) 23), z);
        this.stickers = Vector.deserialize(inputSerializedData, new nfe((byte) 10), z);
        this.dates = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1999405994);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.stickers);
        Vector.serializeInt(outputSerializedData, this.dates);
    }
}
