package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class z2e extends TLMethod {
    public c0c channel;
    private int flags;
    public boolean for_news;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return sld.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.joinChannel";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1097643276);
        int flag = TLObject.setFlag(this.flags, 1, this.for_news);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
    }
}
