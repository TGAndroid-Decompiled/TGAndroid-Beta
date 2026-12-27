package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class xkc extends wkc {
    public int hash;
    public ArrayList<TLRPC.TL_availableReaction> reactions;

    @Override
    public final String getName() {
        return "messages.availableReactions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.reactions = Vector.deserialize(inputSerializedData, new fjc((byte) 8), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1989032621);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.reactions);
    }
}
