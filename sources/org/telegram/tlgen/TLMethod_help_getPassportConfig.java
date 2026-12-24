package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getPassportConfig extends TLMethod<TLRPC.help_PassportConfig> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-966677240);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.help_PassportConfig deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_PassportConfig.TLdeserialize(inputSerializedData, i, z);
    }
}
