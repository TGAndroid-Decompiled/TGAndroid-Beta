package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_initHistoryImport extends TLMethod<TLRPC.TL_messages_historyImport> {
    public TLRPC.InputFile file;
    public int media_count;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(873008187);
        this.peer.serializeToStream(outputSerializedData);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.media_count);
    }

    @Override
    public TLRPC.TL_messages_historyImport deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_historyImport.TLdeserialize(inputSerializedData, i, z);
    }
}
