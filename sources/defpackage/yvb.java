package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yvb extends mub {
    public u3c participant;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantUnmute";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.participant = u3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-431740480);
        this.participant.serializeToStream(outputSerializedData);
    }
}
