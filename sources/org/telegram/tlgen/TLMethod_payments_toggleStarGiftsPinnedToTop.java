package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
public class TLMethod_payments_toggleStarGiftsPinnedToTop extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputPeer peer;
    public ArrayList<TL_stars.InputSavedStarGift> stargift = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(353626032);
        this.peer.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.stargift);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
