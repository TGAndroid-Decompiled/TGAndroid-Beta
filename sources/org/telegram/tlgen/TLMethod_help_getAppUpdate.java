package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getAppUpdate extends TLMethod<TLRPC.help_AppUpdate> {
    public String source;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1378703997);
        outputSerializedData.writeString(this.source);
    }

    @Override
    public TLRPC.help_AppUpdate deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_AppUpdate.TLdeserialize(inputSerializedData, i, z);
    }
}
