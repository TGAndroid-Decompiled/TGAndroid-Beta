package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getAppConfig extends TLMethod<TLRPC.help_AppConfig> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1642330196);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.help_AppConfig deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_AppConfig.TLdeserialize(inputSerializedData, i, z);
    }
}
