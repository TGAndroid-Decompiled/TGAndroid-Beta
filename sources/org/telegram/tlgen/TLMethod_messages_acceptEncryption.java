package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_acceptEncryption extends TLMethod<TLRPC.EncryptedChat> {
    public byte[] g_b;
    public long key_fingerprint;
    public TLRPC.TL_inputEncryptedChat peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1035731989);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.g_b);
        outputSerializedData.writeInt64(this.key_fingerprint);
    }

    @Override
    public TLRPC.EncryptedChat deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.EncryptedChat.TLdeserialize(inputSerializedData, i, z);
    }
}
