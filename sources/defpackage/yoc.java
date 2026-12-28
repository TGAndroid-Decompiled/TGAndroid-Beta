package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class yoc extends TLObject {
    public static final int a = 0;
    public String id;
    public ArrayList<mac> prices = new ArrayList<>();
    public String title;

    @Override
    public final String getName() {
        return "shippingOption";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.prices = Vector.deserialize(inputSerializedData, new wbe((byte) 16), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1239335713);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.prices);
    }
}
