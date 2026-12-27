package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_wallet;
public final class xfc extends x9c {
    public TL_wallet.tonConnectSession session;

    @Override
    public final String getName() {
        return "updateWalletTonConnectSession";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.session = TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1352896014);
        this.session.serializeToStream(outputSerializedData);
    }
}
