package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class vvc extends rvc {
    public long bot_id;
    public ArrayList<tsb> commands;
    public ukc peer;

    @Override
    public final String getName() {
        return "updateBotCommands";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.bot_id = inputSerializedData.readInt64(z);
        this.commands = Vector.deserialize(inputSerializedData, new rfe((byte) 0), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1299263278);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.bot_id);
        Vector.serialize(outputSerializedData, this.commands);
    }
}
