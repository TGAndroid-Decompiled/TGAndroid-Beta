package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wgc extends ugc {
    @Override
    public final String getName() {
        return "messagePeerVoteInputOption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1959634180);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
