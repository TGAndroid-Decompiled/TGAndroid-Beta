package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_channels_reportSpam extends TLMethod<TLRPC.Bool> {
    public TLRPC.InputChannel channel;
    public ArrayList<Integer> id = new ArrayList<>();
    public TLRPC.InputPeer participant;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-196443371);
        this.channel.serializeToStream(outputSerializedData);
        this.participant.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.id);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
