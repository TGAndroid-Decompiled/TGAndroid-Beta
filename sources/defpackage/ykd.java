package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class ykd extends TLMethod {
    public g6c key;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        u3d u3dVar;
        if (1352683077 != i) {
            u3dVar = null;
        } else {
            u3dVar = new u3d();
        }
        return (u3d) TLObject.TLdeserialize("account.privacyRules", u3dVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getPrivacy";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-623130288);
        this.key.serializeToStream(outputSerializedData);
    }
}
