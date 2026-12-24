package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_stories_activateStealthMode extends TLMethod<TLRPC.Updates> {
    private int flags;
    public boolean future;
    public boolean past;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1471926630);
        int flag = TLObject.setFlag(this.flags, 1, this.past);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.future);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
