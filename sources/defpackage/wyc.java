package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wyc extends TLMethod {
    public TLRPC.InputChannel channel;
    public TLRPC.ChannelParticipantsFilter filter;
    public long hash;
    public int limit;
    public int offset;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        oic oicVar;
        if (i != -1699676497) {
            if (i != -266911767) {
                oicVar = null;
            } else {
                oicVar = new oic();
            }
        } else {
            oicVar = new oic();
        }
        return (oic) TLObject.TLdeserialize("channels.ChannelParticipants", oicVar, inputSerializedData, i, z);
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
