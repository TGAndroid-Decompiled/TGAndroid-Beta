package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public final class wwb extends uwb {
    public TL_stars.StarGift gift;
    public ArrayList<hsc> theme_settings;

    @Override
    public final String getName() {
        return "chatThemeUniqueGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars.StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.theme_settings = Vector.deserialize(inputSerializedData, new wbe((byte) 29), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878246344);
        this.gift.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.theme_settings);
    }
}
