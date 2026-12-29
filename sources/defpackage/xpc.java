package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xpc extends TLObject {
    public hpc data;
    public ArrayList<ipc> files;
    private int flags;
    public ipc front_side;
    public byte[] hash;
    public qpc plain_data;
    public ipc reverse_side;
    public ipc selfie;
    public ArrayList<ipc> translation;
    public jqc type;

    public static xpc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (411017418 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.translation = new ArrayList<>();
            tLObject2.files = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (xpc) TLObject.TLdeserialize("secureValue", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "secureValue";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        this.flags = inputSerializedData.readInt32(z);
        this.type = jqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            if (-1964327229 != readInt32) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
            this.data = (hpc) TLObject.TLdeserialize("secureData", tLObject, inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side = ipc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side = ipc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie = ipc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.translation = Vector.deserialize(inputSerializedData, new xrb((byte) 24), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.files = Vector.deserialize(inputSerializedData, new xrb((byte) 24), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data = qpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(411017418);
        outputSerializedData.writeInt32(this.flags);
        this.type.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.data.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.translation);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.files);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeByteArray(this.hash);
    }
}
