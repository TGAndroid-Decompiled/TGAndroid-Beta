package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class wfc extends x9c {
    public ArrayList<Long> session_ids;

    @Override
    public final String getName() {
        return "updateWalletTonConnectPendingDisconnect";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session_ids = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-772898407);
        Vector.serializeLong(outputSerializedData, this.session_ids);
    }
}
