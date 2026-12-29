package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class y5d extends TLObject {
    public ArrayList<xzb> connected_bots;
    public ArrayList<k2d> users;

    @Override
    public final String getName() {
        return "account.connectedBots";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.connected_bots = Vector.deserialize(inputSerializedData, new wxc((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(400029819);
        Vector.serialize(outputSerializedData, this.connected_bots);
        Vector.serialize(outputSerializedData, this.users);
    }
}
