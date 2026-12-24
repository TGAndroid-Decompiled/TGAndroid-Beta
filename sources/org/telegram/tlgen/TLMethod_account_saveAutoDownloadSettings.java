package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_account_saveAutoDownloadSettings extends TLMethod<TLRPC.Bool> {
    private int flags;
    public boolean high;
    public boolean low;
    public TLRPC.TL_autoDownloadSettings settings;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1995661875);
        int flag = TLObject.setFlag(this.flags, 1, this.low);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.high);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
