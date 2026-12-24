package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_uploadImportedMedia extends TLMethod<TLRPC.MessageMedia> {
    public String file_name;
    public long import_id;
    public TLRPC.InputMedia media;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(713433234);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.import_id);
        outputSerializedData.writeString(this.file_name);
        this.media.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.MessageMedia deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
    }
}
