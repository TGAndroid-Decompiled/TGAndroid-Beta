package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public class TLMethod_communities_getParticipantJoinedChats extends TLMethod<TL_communities.ParticipantJoinedChats> {
    public TLRPC.InputChannel community;
    public TLRPC.InputPeer participant;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-125916245);
        this.community.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_communities.ParticipantJoinedChats deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_communities.ParticipantJoinedChats.TLdeserialize(inputSerializedData, i, z);
    }
}
