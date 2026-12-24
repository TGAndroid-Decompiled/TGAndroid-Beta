package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_getResaleStarGiftsMerged extends TLMethod<TL_stars.resaleStarGifts> {
    public long attributes_hash;
    public int flags;
    public int limit;
    public String offset;
    public String query;
    public boolean sort_by_num;
    public boolean sort_by_price;
    public boolean sort_desc;
    public boolean stars_only;
    public boolean ton_only;
    public ArrayList<Long> gift_ids = new ArrayList<>();
    public ArrayList<TL_stars.StarGiftAttributeId> attributes = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1831727789);
        int flag = TLObject.setFlag(this.flags, 2, this.sort_by_price);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.sort_by_num);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.sort_desc);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.stars_only);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 64, this.ton_only);
        this.flags = flag5;
        ArrayList<TL_stars.StarGiftAttributeId> arrayList = this.attributes;
        boolean z2 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        int flag6 = TLObject.setFlag(flag5, 8, z);
        this.flags = flag6;
        String str = this.query;
        if (str != null && !str.isEmpty()) {
            z2 = true;
        }
        int flag7 = TLObject.setFlag(flag6, 128, z2);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.attributes_hash);
        }
        Vector.serializeLong(outputSerializedData, this.gift_ids);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.query);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_stars.resaleStarGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.resaleStarGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
