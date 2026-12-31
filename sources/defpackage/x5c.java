package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class x5c extends w5c {
    public int flags;
    public boolean noautolink;
    public boolean rtl;
    public ArrayList<wjc> blocks = new ArrayList<>();
    public ArrayList<w4c> photos = new ArrayList<>();
    public ArrayList<c1c> documents = new ArrayList<>();
    public ArrayList<w7c> users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputRichMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtl = TLObject.hasFlag(readInt32, 1);
        this.noautolink = TLObject.hasFlag(this.flags, 2);
        this.blocks = Vector.deserialize(inputSerializedData, new une((byte) 14), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.photos = Vector.deserialize(inputSerializedData, new nkb((byte) 16), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.documents = Vector.deserialize(inputSerializedData, new nkb((byte) 15), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.users = Vector.deserialize(inputSerializedData, new nkb((byte) 13), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-456898052);
        int flag = TLObject.setFlag(this.flags, 1, this.rtl);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.noautolink);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.blocks);
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.photos);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.documents);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.users);
        }
    }
}
