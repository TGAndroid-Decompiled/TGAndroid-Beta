package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ymc extends TLObject {
    public static final int a = 0;
    public String title;
    public String url;

    @Override
    public final String getName() {
        return "paymentFormMethod";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1996951013);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.title);
    }
}
