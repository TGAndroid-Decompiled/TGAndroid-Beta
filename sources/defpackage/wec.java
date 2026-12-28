package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class wec extends ibc {
    public ArrayList<nsc> list;

    @Override
    public final String getName() {
        return "messageActionTodoAppendTasks";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.list = Vector.deserialize(inputSerializedData, new dpb((byte) 19), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-940721021);
        Vector.serialize(outputSerializedData, this.list);
    }
}
