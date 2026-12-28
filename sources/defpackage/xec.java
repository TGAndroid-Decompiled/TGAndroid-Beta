package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class xec extends ibc {
    public ArrayList<Integer> completed;
    public ArrayList<Integer> incompleted;

    @Override
    public final String getName() {
        return "messageActionTodoCompletions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.completed = Vector.deserializeInt(inputSerializedData, z);
        this.incompleted = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-864265079);
        Vector.serializeInt(outputSerializedData, this.completed);
        Vector.serializeInt(outputSerializedData, this.incompleted);
    }
}
