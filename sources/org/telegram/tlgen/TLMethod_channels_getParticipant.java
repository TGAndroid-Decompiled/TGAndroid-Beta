package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_getParticipant extends TLMethod<TLRPC.TL_channels_channelParticipant> {
    public TLRPC.InputChannel channel;
    public TLRPC.InputPeer participant;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1599378234);
        this.channel.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_channels_channelParticipant deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_channels_channelParticipant.TLdeserialize(inputSerializedData, i, z);
    }
}
