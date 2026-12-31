package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class zyb extends TLObject {
    public static final int a = 0;
    public String semantics;
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override
    public final String getName() {
        return "groupCallParticipantVideoSourceGroup";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.semantics = inputSerializedData.readString(z);
        this.sources = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-592373577);
        outputSerializedData.writeString(this.semantics);
        Vector.serializeInt(outputSerializedData, this.sources);
    }
}
