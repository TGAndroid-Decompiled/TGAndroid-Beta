package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_receivedQueue extends TLMethod<Vector<Vector.Long>> {
    public int max_qts;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1436924774);
        outputSerializedData.writeInt32(this.max_qts);
    }

    @Override
    public Vector<Vector.Long> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeLong(inputSerializedData, i, z);
    }
}
