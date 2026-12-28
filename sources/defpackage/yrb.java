package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yrb extends TLObject {
    public String description;
    public int flags;
    public TLRPC.Document sticker;
    public String title;

    public static yrb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (1510606445 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (yrb) TLObject.TLdeserialize("businessIntro", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessIntro";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        this.description = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1510606445);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.description);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.sticker.serializeToStream(outputSerializedData);
        }
    }
}
