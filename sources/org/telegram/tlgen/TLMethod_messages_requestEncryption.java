package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_requestEncryption extends TLMethod<TLRPC.EncryptedChat> {
    public byte[] g_a;
    public int random_id;
    public TLRPC.InputUser user_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-162681021);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.random_id);
        outputSerializedData.writeByteArray(this.g_a);
    }

    @Override
    public TLRPC.EncryptedChat deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EncryptedChat.TLdeserialize(inputSerializedData, i, z);
    }
}
