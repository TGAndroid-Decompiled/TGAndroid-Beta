package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class vwd extends TLMethod {
    public y4c key;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qed qedVar;
        if (1352683077 != i) {
            qedVar = null;
        } else {
            qedVar = new qed();
        }
        return (qed) TLObject.TLdeserialize("account.privacyRules", qedVar, inputSerializedData, i, z);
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
