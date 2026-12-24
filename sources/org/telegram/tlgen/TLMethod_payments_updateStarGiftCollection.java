package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_updateStarGiftCollection extends TLMethod<TL_stars.TL_starGiftCollection> {
    public int collection_id;
    public int flags;
    public TLRPC.InputPeer peer;
    public String title;
    public ArrayList<TL_stars.InputSavedStarGift> delete_stargift = new ArrayList<>();
    public ArrayList<TL_stars.InputSavedStarGift> add_stargift = new ArrayList<>();
    public ArrayList<TL_stars.InputSavedStarGift> order = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1339932391);
        int i = this.flags;
        if (this.title != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.collection_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.delete_stargift);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.add_stargift);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.order);
        }
    }

    @Override
    public TL_stars.TL_starGiftCollection deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
    }
}
