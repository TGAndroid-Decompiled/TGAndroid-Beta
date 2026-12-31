package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class wmd extends vmd {
    public long hash;
    public ArrayList<qzc> packs;
    public ArrayList<TLRPC.Document> stickers;

    @Override
    public final String getName() {
        return "messages.favedStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.packs = Vector.deserialize(inputSerializedData, new zgc((byte) 16), z);
        this.stickers = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(750063767);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.stickers);
    }
}
