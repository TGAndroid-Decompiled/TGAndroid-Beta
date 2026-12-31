package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class zqd extends TLObject {
    public ArrayList<iqb> chats;
    public fwc gift;
    public exc state;
    public int timeout;
    public ixc user_state;
    public ArrayList<s8d> users;

    @Override
    public final String getName() {
        return "payments.starGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = exc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = ixc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.timeout = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new une((byte) 10), z);
        this.chats = Vector.deserialize(inputSerializedData, new zgc((byte) 27), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1798960364);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.timeout);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }
}
