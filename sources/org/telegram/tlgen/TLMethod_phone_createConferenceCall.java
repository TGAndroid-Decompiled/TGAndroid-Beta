package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_phone_createConferenceCall extends TLMethod<TLRPC.Updates> {
    public byte[] block;
    private int flags;
    public boolean muted;
    public TLRPC.TL_dataJSON params;
    public byte[] public_key;
    public int random_id;
    public boolean video_stopped;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2097431739);
        int flag = TLObject.setFlag(this.flags, 1, this.muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.video_stopped);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.random_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBytes(this.public_key);
            outputSerializedData.writeByteArray(this.block);
            this.params.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
