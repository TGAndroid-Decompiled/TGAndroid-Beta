package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class w2e extends TLMethod {
    public c0c channel;
    public cqb filter;
    public long hash;
    public int limit;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        hhd hhdVar;
        if (i != -1699676497) {
            if (i != -266911767) {
                hhdVar = null;
            } else {
                hhdVar = new hhd();
            }
        } else {
            hhdVar = new hhd();
        }
        return (hhd) TLObject.TLdeserialize("channels.ChannelParticipants", hhdVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getParticipants";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2010044880);
        this.channel.serializeToStream(outputSerializedData);
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
