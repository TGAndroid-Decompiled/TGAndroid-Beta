package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_confirmCall extends TLMethod<TL_phone.TL_phone_phoneCall> {
    public byte[] g_a;
    public long key_fingerprint;
    public TLRPC.TL_inputPhoneCall peer;
    public TL_phone.PhoneCallProtocol protocol;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(788404002);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.g_a);
        outputSerializedData.writeInt64(this.key_fingerprint);
        this.protocol.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_phone.TL_phone_phoneCall deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.TL_phone_phoneCall.TLdeserialize(inputSerializedData, i, z);
    }
}
