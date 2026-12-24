package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_reportSponsoredMessage extends TLMethod<TLRPC.channels_SponsoredMessageReportResult> {
    public byte[] option;
    public byte[] random_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(315355332);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeByteArray(this.option);
    }

    @Override
    public TLRPC.channels_SponsoredMessageReportResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.channels_SponsoredMessageReportResult.TLdeserialize(inputSerializedData, i, z);
    }
}
