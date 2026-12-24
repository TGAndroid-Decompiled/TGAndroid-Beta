package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_contacts_getBirthdays extends TLMethod<TL_account.contactBirthdays> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-621959068);
    }

    @Override
    public TL_account.contactBirthdays deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.contactBirthdays.TLdeserialize(inputSerializedData, i, z);
    }
}
