package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class yqd extends TLObject {
    public ArrayList<iqb> chats;
    public ArrayList<bxc> gifts;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionAcquiredGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gifts = Vector.deserialize(inputSerializedData, new ppd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2103169520);
        Vector.serialize(outputSerializedData, this.gifts);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
