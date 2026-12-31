package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class vvc extends qvc {
    public y5c stargift;

    @Override
    public final String getName() {
        return "inputShareThemeGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stargift = y5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1069099867);
        this.stargift.serializeToStream(outputSerializedData);
    }
}
