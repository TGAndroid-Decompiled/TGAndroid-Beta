package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_contacts_deleteContacts extends TLMethod<TLRPC.Updates> {
    public ArrayList<TLRPC.InputUser> id = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(157945344);
        Vector.serialize(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
