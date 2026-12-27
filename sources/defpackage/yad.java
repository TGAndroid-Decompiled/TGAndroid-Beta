package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class yad extends TLMethod {
    public NativeByteBuffer data;
    public l4c peer;
    public long random_id;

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
        return "messages.sendEncryptedService";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(852769188);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeByteBuffer(this.data);
    }
}
