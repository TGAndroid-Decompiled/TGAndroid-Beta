package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_channels_inviteToChannel extends TLMethod<TLRPC.TL_messages_invitedUsers> {
    public TLRPC.InputChannel channel;
    public ArrayList<TLRPC.InputUser> users = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-907854508);
        this.channel.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }

    @Override
    public TLRPC.TL_messages_invitedUsers deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_invitedUsers.TLdeserialize(inputSerializedData, i, z);
    }
}
