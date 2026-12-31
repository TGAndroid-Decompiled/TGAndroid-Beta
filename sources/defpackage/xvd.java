package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class xvd extends TLMethod {
    public yzb link;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return lnb.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.createBusinessChatLink";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2007898482);
        this.link.serializeToStream(outputSerializedData);
    }
}
