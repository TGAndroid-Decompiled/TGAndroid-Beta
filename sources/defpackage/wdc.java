package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wdc extends mdc {
    private int flags;

    @Override
    public final String getName() {
        return "mediaAreaSuggestedReaction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.dark = TLObject.hasFlag(readInt32, 1);
        this.flipped = TLObject.hasFlag(this.flags, 2);
        this.coordinates = ndc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(340088945);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.flipped);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.coordinates.serializeToStream(outputSerializedData);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
