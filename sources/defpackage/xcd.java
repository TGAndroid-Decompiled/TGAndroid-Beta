package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class xcd extends ucd {
    public ArrayList<TLRPC.Document> icons;

    @Override
    public final String getName() {
        return "webPageAttributeStarGiftCollection";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.icons = Vector.deserialize(inputSerializedData, new une((byte) 9), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(835375875);
        Vector.serialize(outputSerializedData, this.icons);
    }
}
