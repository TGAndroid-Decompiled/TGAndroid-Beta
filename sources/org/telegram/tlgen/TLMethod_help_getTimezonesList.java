package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getTimezonesList extends TLMethod<TLRPC.help_timezonesList> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1236468288);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.help_timezonesList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_timezonesList.TLdeserialize(inputSerializedData, i, z);
    }
}
