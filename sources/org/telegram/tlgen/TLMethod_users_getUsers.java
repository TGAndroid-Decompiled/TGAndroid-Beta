package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_users_getUsers extends TLMethod<Vector<TLRPC.User>> {
    public ArrayList<TLRPC.InputUser> id = new ArrayList<>();

    @Override
    public Vector<TLRPC.User> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new b0c((byte) 21));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(227648840);
        Vector.serialize(outputSerializedData, this.id);
    }
}
