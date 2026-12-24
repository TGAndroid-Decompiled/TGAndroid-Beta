package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_bots_invokeWebViewCustomMethod extends TLMethod<TLRPC.TL_dataJSON> {
    public TLRPC.InputUser bot;
    public String custom_method;
    public TLRPC.TL_dataJSON params;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(142591463);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.custom_method);
        this.params.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_dataJSON deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, i, z);
    }
}
