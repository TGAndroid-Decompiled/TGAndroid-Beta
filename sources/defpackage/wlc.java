package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class wlc extends vlc {
    public long hash;
    public ArrayList<o9c> packs;
    public ArrayList<TLRPC.Document> stickers;

    @Override
    public final String getName() {
        return "messages.favedStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.packs = Vector.deserialize(inputSerializedData, new ald((byte) 21), z);
        this.stickers = Vector.deserialize(inputSerializedData, new akd((byte) 24), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(750063767);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.packs);
        Vector.serialize(outputSerializedData, this.stickers);
    }
}
