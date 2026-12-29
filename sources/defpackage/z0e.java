package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class z0e extends TLMethod {
    public int from_version;
    public String lang_code;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        y1c y1cVar;
        if (1556570557 != i) {
            y1cVar = null;
        } else {
            y1cVar = new y1c();
        }
        return (y1c) TLObject.TLdeserialize("emojiKeywordsDifference", y1cVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getEmojiKeywordsDifference";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(352892591);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }
}
