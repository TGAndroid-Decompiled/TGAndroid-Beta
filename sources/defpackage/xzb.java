package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xzb extends TLObject {
    public boolean contacts;
    public boolean exclude_selected;
    public boolean existing_chats;
    public int flags;
    public boolean new_chats;
    public boolean non_contacts;
    public ArrayList<w7c> users = new ArrayList<>();
    public ArrayList<w7c> exclude_users = new ArrayList<>();

    @Override
    public final String getName() {
        return "inputBusinessBotRecipients";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.existing_chats = TLObject.hasFlag(readInt32, 1);
        this.new_chats = TLObject.hasFlag(this.flags, 2);
        this.contacts = TLObject.hasFlag(this.flags, 4);
        this.non_contacts = TLObject.hasFlag(this.flags, 8);
        this.exclude_selected = TLObject.hasFlag(this.flags, 32);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.users = Vector.deserialize(inputSerializedData, new nkb((byte) 13), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.exclude_users = Vector.deserialize(inputSerializedData, new nkb((byte) 13), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-991587810);
        int flag = TLObject.setFlag(this.flags, 1, this.existing_chats);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.new_chats);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.contacts);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.non_contacts);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.exclude_selected);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.users);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.exclude_users);
        }
    }
}
