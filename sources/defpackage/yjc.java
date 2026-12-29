package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class yjc extends TLObject {
    public TL_iv.RichText credit;
    public TL_iv.RichText text;

    public static yjc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1869903447 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (yjc) TLObject.TLdeserialize("pageCaption", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "pageCaption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.credit = TL_iv.RichText.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1869903447);
        this.text.serializeToStream(outputSerializedData);
        this.credit.serializeToStream(outputSerializedData);
    }
}
