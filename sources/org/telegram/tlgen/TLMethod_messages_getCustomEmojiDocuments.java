package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getCustomEmojiDocuments extends TLMethod<Vector<TLRPC.Document>> {
    public ArrayList<Long> document_id = new ArrayList<>();

    @Override
    public Vector<TLRPC.Document> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new j0c((byte) 21));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-643100844);
        Vector.serializeLong(outputSerializedData, this.document_id);
    }
}
