package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class yud extends TLObject {
    public String domain;
    public int expires;
    public String payload;

    @Override
    public final String getName() {
        return "wallet.proofChallenge";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.payload = inputSerializedData.readString(z);
        this.expires = inputSerializedData.readInt32(z);
        this.domain = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1713105145);
        outputSerializedData.writeString(this.payload);
        outputSerializedData.writeInt32(this.expires);
        outputSerializedData.writeString(this.domain);
    }
}
