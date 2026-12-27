package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class zoc extends yoc {
    public ArrayList<TLRPC.Chat> chats;
    public ArrayList<TL_stars.StarGift> gifts;
    public int hash;
    public ArrayList<TLRPC.User> users;

    @Override
    public final String getName() {
        return "payments.starGifts";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.gifts = Vector.deserialize(inputSerializedData, new dld((byte) 14), z);
        this.chats = Vector.deserialize(inputSerializedData, new akd((byte) 11), z);
        this.users = Vector.deserialize(inputSerializedData, new akd((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(785918357);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.gifts);
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
