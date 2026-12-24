package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public class TLMethod_payments_getConnectedStarRefBot extends TLMethod<TL_payments.connectedStarRefBots> {
    public TLRPC.InputUser bot;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1210476304);
        this.peer.serializeToStream(outputSerializedData);
        this.bot.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_payments.connectedStarRefBots deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.connectedStarRefBots.TLdeserialize(inputSerializedData, i, z);
    }
}
