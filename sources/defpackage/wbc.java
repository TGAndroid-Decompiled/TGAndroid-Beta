package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class wbc extends x9c {
    public TLRPC.EmojiGameInfo info;

    @Override
    public final String getName() {
        return "updateEmojiGameInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.info = TLRPC.EmojiGameInfo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-73640838);
        this.info.serializeToStream(outputSerializedData);
    }
}
