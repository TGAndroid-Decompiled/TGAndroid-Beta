package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ycd extends ucd {
    public boolean emojis;
    public ArrayList<TLRPC.Document> stickers;
    public boolean text_color;

    @Override
    public final String getName() {
        return "webPageAttributeStickerSet";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.emojis = TLObject.hasFlag(readInt32, 1);
        this.text_color = TLObject.hasFlag(this.flags, 2);
        this.stickers = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1355547603);
        int flag = TLObject.setFlag(this.flags, 1, this.emojis);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.text_color);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.stickers);
    }
}
