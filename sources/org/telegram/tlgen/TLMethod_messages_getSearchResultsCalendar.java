package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getSearchResultsCalendar extends TLMethod<TLRPC.TL_messages_searchResultsCalendar> {
    public TLRPC.MessagesFilter filter;
    private int flags;
    public int offset_date;
    public int offset_id;
    public TLRPC.InputPeer peer;
    public TLRPC.InputPeer saved_peer_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1789130429);
        int i = this.flags;
        if (this.saved_peer_id != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 4, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        this.filter.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.offset_date);
    }

    @Override
    public TLRPC.TL_messages_searchResultsCalendar deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_searchResultsCalendar.TLdeserialize(inputSerializedData, i, z);
    }
}
