package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class x5e extends TLMethod {
    public int id;
    public String message;
    public byte[] option;
    public h4c peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return jrc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "ephemeral.reportMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2029718849);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeByteArray(this.option);
        outputSerializedData.writeString(this.message);
    }
}
