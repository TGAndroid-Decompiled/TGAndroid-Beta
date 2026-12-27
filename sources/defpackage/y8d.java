package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y8d extends TLMethod {
    public TLRPC.InputFile file;
    public int media_count;
    public TLRPC.InputPeer peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (375566091 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (hmc) TLObject.TLdeserialize("messages.historyImport", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.initHistoryImport";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(873008187);
        this.peer.serializeToStream(outputSerializedData);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.media_count);
    }
}
