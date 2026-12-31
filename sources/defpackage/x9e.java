package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x9e extends TLMethod {
    public int msg_id;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-1506535550 != i) {
            tLObject = null;
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.messages = new ArrayList<>();
            tLObject2.chats = new ArrayList<>();
            tLObject2.users = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (jmd) TLObject.TLdeserialize("messages.discussionMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getDiscussionMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1147761405);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }
}
