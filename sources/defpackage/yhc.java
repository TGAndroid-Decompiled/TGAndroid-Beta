package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class yhc extends xhc {
    public long hash;
    public ArrayList<TLRPC.WallPaper> wallpapers;

    @Override
    public final String getName() {
        return "account.wallPapers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.wallpapers = Vector.deserialize(inputSerializedData, new b1c((byte) 18), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-842824308);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.wallpapers);
    }
}
