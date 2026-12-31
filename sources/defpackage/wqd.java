package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class wqd extends vqd {
    public ArrayList<gwc> auctions;
    public ArrayList<iqb> chats;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "payments.starGiftActiveAuctions";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.auctions = Vector.deserialize(inputSerializedData, new ppd((byte) 10), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1359565892);
        Vector.serialize(outputSerializedData, this.auctions);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
