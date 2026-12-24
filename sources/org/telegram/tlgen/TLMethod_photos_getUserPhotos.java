package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_photos_getUserPhotos extends TLMethod<TLRPC.photos_Photos> {
    public int limit;
    public long max_id;
    public int offset;
    public TLRPC.InputUser user_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1848823128);
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt64(this.max_id);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.photos_Photos deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.photos_Photos.TLdeserialize(inputSerializedData, i, z);
    }
}
