package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class w8d extends v8d {
    public ArrayList<TLRPC.MessageEntity> entities;
    private int flags;
    public String message;
    public boolean update_app;

    @Override
    public final String getName() {
        return "help.deepLinkInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.update_app = TLObject.hasFlag(readInt32, 1);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1783556146);
        int flag = TLObject.setFlag(this.flags, 1, this.update_app);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
