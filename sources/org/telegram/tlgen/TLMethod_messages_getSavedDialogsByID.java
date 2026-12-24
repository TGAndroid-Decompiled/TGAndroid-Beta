package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getSavedDialogsByID extends TLMethod<TLRPC.messages_SavedDialogs> {
    private int flags;
    public ArrayList<TLRPC.InputPeer> ids = new ArrayList<>();
    public TLRPC.InputPeer parent_peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1869585558);
        int i = this.flags;
        if (this.parent_peer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.parent_peer.serializeToStream(outputSerializedData);
        }
        Vector.serialize(outputSerializedData, this.ids);
    }

    @Override
    public TLRPC.messages_SavedDialogs deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SavedDialogs.TLdeserialize(inputSerializedData, i, z);
    }
}
