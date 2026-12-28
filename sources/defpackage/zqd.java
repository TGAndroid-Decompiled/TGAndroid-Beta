package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class zqd extends TLMethod {
    public h2c channel;
    public nub filter;
    public long hash;
    public int limit;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        l6d l6dVar;
        if (i != -1699676497) {
            if (i != -266911767) {
                l6dVar = null;
            } else {
                l6dVar = new l6d();
            }
        } else {
            l6dVar = new l6d();
        }
        return (l6d) TLObject.TLdeserialize("channels.ChannelParticipants", l6dVar, inputSerializedData, i, z);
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
