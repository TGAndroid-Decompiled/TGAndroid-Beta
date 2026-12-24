package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getTermsOfServiceUpdate extends TLMethod<TLRPC.help_TermsOfServiceUpdate> {
    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(749019089);
    }

    @Override
    public TLRPC.help_TermsOfServiceUpdate deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_TermsOfServiceUpdate.TLdeserialize(inputSerializedData, i, z);
    }
}
