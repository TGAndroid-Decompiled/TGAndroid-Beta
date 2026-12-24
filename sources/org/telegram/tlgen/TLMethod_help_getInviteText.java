package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getInviteText extends TLMethod<TLRPC.TL_help_inviteText> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1295590211);
    }

    @Override
    public TLRPC.TL_help_inviteText deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_help_inviteText.TLdeserialize(inputSerializedData, i, z);
    }
}
