package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_channels_getAdminLog extends TLMethod<TLRPC.TL_channels_adminLogResults> {
    public ArrayList<TLRPC.InputUser> admins = new ArrayList<>();
    public TLRPC.InputChannel channel;
    public TLRPC.TL_channelAdminLogEventsFilter events_filter;
    public int flags;
    public int limit;
    public long max_id;
    public long min_id;
    public String q;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(870184064);
        int i = this.flags;
        if (this.events_filter != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.channel.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.q);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.events_filter.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.admins);
        }
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt64(this.min_id);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.TL_channels_adminLogResults deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_channels_adminLogResults.TLdeserialize(inputSerializedData, i, z);
    }
}
