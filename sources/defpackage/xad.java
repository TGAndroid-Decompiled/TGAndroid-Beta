package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xad extends TLMethod {
    public NativeByteBuffer data;
    public TLRPC.InputEncryptedFile file;
    private int flags;
    public l4c peer;
    public long random_id;
    public boolean silent;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return jnc.a(inputSerializedData, i, z);
    }

    @Override
    public final void freeResources() {
        NativeByteBuffer nativeByteBuffer;
        if (!this.disableFree && (nativeByteBuffer = this.data) != null) {
            nativeByteBuffer.reuse();
            this.data = null;
        }
    }

    @Override
    public final String getName() {
        return "messages.sendEncryptedFile";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1431914525);
        int flag = TLObject.setFlag(this.flags, 1, this.silent);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeByteBuffer(this.data);
        this.file.serializeToStream(outputSerializedData);
    }
}
