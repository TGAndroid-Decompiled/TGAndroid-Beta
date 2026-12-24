package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_upload_getCdnFileHashes extends TLMethod<Vector<TLRPC.TL_fileHash>> {
    public byte[] file_token;
    public long offset;

    @Override
    public Vector<TLRPC.TL_fileHash> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new u1c((byte) 25));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1847836879);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeInt64(this.offset);
    }
}
