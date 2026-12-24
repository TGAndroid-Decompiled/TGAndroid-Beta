package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getWebPage extends TLMethod<TLRPC.TL_messages_webPage> {
    public int hash;
    public String url;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1919511901);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.TL_messages_webPage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_webPage.TLdeserialize(inputSerializedData, i, z);
    }
}
