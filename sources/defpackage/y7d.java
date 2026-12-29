package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class y7d extends TLObject {
    public String active_provider;
    public String effort;
    public boolean effort_supported;
    private int flags;
    public ArrayList<u7d> keys;
    public String model;
    public String model_name;

    public static y7d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1107246551 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.keys = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (y7d) TLObject.TLdeserialize("agent.settings", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "agent.settings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.effort_supported = TLObject.hasFlag(readInt32, 16);
        this.keys = Vector.deserialize(inputSerializedData, new wxc((byte) 22), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.active_provider = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.model = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.model_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.effort = inputSerializedData.readString(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        outputSerializedData.writeInt32(1107246551);
        int flag = TLObject.setFlag(this.flags, 16, this.effort_supported);
        this.flags = flag;
        boolean z4 = false;
        if (this.active_provider != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.model != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 2, z2);
        this.flags = flag3;
        if (this.model_name != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 4, z3);
        this.flags = flag4;
        if (this.effort != null) {
            z4 = true;
        }
        int flag5 = TLObject.setFlag(flag4, 8, z4);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        Vector.serialize(outputSerializedData, this.keys);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.active_provider);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.model);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.model_name);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.effort);
        }
    }
}
