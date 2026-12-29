package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class zjd extends TLObject {
    public ytc votes_graph;

    @Override
    public final String getName() {
        return "stats.pollStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.votes_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(697941741);
        this.votes_graph.serializeToStream(outputSerializedData);
    }
}
