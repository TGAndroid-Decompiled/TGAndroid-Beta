package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_stickers_suggestShortName extends TLMethod<TLRPC.TL_stickers_suggestedShortName> {
    public String title;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1303364867);
        outputSerializedData.writeString(this.title);
    }

    @Override
    public TLRPC.TL_stickers_suggestedShortName deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_stickers_suggestedShortName.TLdeserialize(inputSerializedData, i, z);
    }
}
