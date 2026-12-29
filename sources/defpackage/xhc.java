package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class xhc extends whc {
    public TLRPC.MessageMedia media;

    @Override
    public final String getName() {
        return "messageExtendedMedia";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-297296796);
        this.media.serializeToStream(outputSerializedData);
    }
}
