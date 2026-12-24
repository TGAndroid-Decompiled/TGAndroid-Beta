package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_contacts_getContacts extends TLMethod<TLRPC.contacts_Contacts> {
    public long hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1574346258);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.contacts_Contacts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.contacts_Contacts.TLdeserialize(inputSerializedData, i, z);
    }
}
