package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class zob extends tnb {
    public long approved_by;
    public kxb invite;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionParticipantJoinByRequest";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.invite = kxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.approved_by = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1347021750);
        this.invite.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.approved_by);
    }
}
