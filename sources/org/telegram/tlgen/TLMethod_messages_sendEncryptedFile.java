package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_sendEncryptedFile extends TLMethod<TLRPC.messages_SentEncryptedMessage> {
    public NativeByteBuffer data;
    public TLRPC.InputEncryptedFile file;
    private int flags;
    public TLRPC.TL_inputEncryptedChat peer;
    public long random_id;
    public boolean silent;

    @Override
    public void freeResources() {
        NativeByteBuffer nativeByteBuffer;
        if (!this.disableFree && (nativeByteBuffer = this.data) != null) {
            nativeByteBuffer.reuse();
            this.data = null;
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1431914525);
        int flag = TLObject.setFlag(this.flags, 1, this.silent);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeByteBuffer(this.data);
        this.file.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.messages_SentEncryptedMessage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SentEncryptedMessage.TLdeserialize(inputSerializedData, i, z);
    }
}
