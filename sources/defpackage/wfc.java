package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wfc extends mfc {
    @Override
    public final String getName() {
        return "messageMediaGame";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (-1107729093 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.game = (kyb) TLObject.TLdeserialize("game", tLObject, inputSerializedData, readInt32, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-38694904);
        this.game.serializeToStream(outputSerializedData);
    }
}
