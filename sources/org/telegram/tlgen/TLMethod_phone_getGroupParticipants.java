package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_getGroupParticipants extends TLMethod<TL_phone.groupParticipants> {
    public TLRPC.InputGroupCall call;
    public int limit;
    public String offset;
    public ArrayList<TLRPC.InputPeer> ids = new ArrayList<>();
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-984033109);
        this.call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.ids);
        Vector.serializeInt(outputSerializedData, this.sources);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_phone.groupParticipants deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupParticipants.TLdeserialize(inputSerializedData, i, z);
    }
}
