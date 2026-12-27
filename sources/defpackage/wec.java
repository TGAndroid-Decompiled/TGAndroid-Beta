package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class wec extends x9c {
    public TLRPC.auth_SentCode sent_code;

    @Override
    public final String getName() {
        return "updateSentPhoneCode";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sent_code = TLRPC.auth_SentCode.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1347068303);
        this.sent_code.serializeToStream(outputSerializedData);
    }
}
