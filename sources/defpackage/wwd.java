package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class wwd extends TLMethod {
    public p5c participant;
    public p5c peer;
    public String rank;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.editChatParticipantRank";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1609616720);
        this.peer.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.rank);
    }
}
