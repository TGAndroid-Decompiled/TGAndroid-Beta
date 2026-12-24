package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_contacts_importContacts extends TLMethod<TLRPC.TL_contacts_importedContacts> {
    public ArrayList<TLRPC.TL_inputPhoneContact> contacts = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(746589157);
        Vector.serialize(outputSerializedData, this.contacts);
    }

    @Override
    public TLRPC.TL_contacts_importedContacts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_contacts_importedContacts.TLdeserialize(inputSerializedData, i, z);
    }
}
