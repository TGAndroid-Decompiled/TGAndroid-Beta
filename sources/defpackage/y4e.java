package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class y4e extends TLMethod {
    public byte[] option;
    public byte[] random_id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2073059774) {
            if (i != -1384544183) {
                if (i != 1044107055) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
            } else {
                tLObject = new TLObject();
            }
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.options = new ArrayList<>();
            tLObject = tLObject2;
        }
        return (j9d) TLObject.TLdeserialize("channels.SponsoredMessageReportResult", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.reportSponsoredMessage";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(315355332);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeByteArray(this.option);
    }
}
