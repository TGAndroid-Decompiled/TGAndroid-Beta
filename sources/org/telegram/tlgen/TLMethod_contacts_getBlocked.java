package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_getBlocked extends TLMethod<TLRPC.contacts_Blocked> {
    private int flags;
    public int limit;
    public boolean my_stories_from;
    public int offset;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1702457472);
        int flag = TLObject.setFlag(this.flags, 1, this.my_stories_from);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.contacts_Blocked deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.contacts_Blocked.TLdeserialize(inputSerializedData, i, z);
    }
}
