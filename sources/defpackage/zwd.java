package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class zwd extends TLMethod {
    public String format;
    public r7c theme;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return c1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "account.getTheme";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(978872812);
        outputSerializedData.writeString(this.format);
        this.theme.serializeToStream(outputSerializedData);
    }
}
