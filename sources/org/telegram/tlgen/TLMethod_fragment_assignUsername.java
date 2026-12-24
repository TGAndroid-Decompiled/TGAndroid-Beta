package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public class TLMethod_fragment_assignUsername extends TLMethod<TL_fragment.AssignUsernameResult> {
    private int flags;
    public TLRPC.InputPeer peer;
    public String username;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1657372132);
        int i = this.flags;
        if (this.peer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.username);
    }

    @Override
    public TL_fragment.AssignUsernameResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_fragment.AssignUsernameResult.TLdeserialize(inputSerializedData, i, z);
    }
}
