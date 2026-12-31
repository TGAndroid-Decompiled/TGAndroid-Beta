package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x2e extends TLMethod {
    private int flags;
    public boolean for_live_stories;
    public boolean for_paid_reactions;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-191450938 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.peers = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (khd) TLObject.TLdeserialize("channels.sendAsPeers", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "channels.getSendAs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-410672065);
        int flag = TLObject.setFlag(this.flags, 1, this.for_paid_reactions);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.for_live_stories);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
    }
}
