package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getCountriesList extends TLMethod<TLRPC.help_CountriesList> {
    public int hash;
    public String lang_code;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1935116200);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.help_CountriesList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_CountriesList.TLdeserialize(inputSerializedData, i, z);
    }
}
