package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;
public final class xic extends TLObject {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TL_chatlists.TL_exportedChatlistInvite> invites;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "chatlists.exportedInvites";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invites = Vector.deserialize(inputSerializedData, new b1c((byte) 26), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(279670215);
        Vector.serialize(outputSerializedData, this.invites);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
