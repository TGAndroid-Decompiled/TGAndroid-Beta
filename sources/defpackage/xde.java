package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xde extends TLMethod {
    public ArrayList<s3c> metrics;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new ctd((byte) 14));
    }

    @Override
    public final String getName() {
        return "messages.reportReadMetrics";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1080542694);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.metrics);
    }
}
