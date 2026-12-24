package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getUnlistedStarGifts extends TLMethod<TL_stars.unlistedStarGifts> {
    private int flags;
    public int gift_num;
    public int limit;
    public boolean offerable;
    public String offset;
    public ArrayList<Long> gift_ids = new ArrayList<>();
    public ArrayList<TL_stars.StarGiftAttributeId> attributes = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-73466747);
        boolean z2 = true;
        int flag = TLObject.setFlag(this.flags, 1, this.offerable);
        this.flags = flag;
        ArrayList<TL_stars.StarGiftAttributeId> arrayList = this.attributes;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        if (this.gift_num == 0) {
            z2 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serializeLong(outputSerializedData, this.gift_ids);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stars.unlistedStarGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.unlistedStarGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
