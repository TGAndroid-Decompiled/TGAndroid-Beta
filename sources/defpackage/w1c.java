package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
public final class w1c extends TLObject {
    public int no_activity_days;
    public TL_account.TL_businessRecipients recipients;
    public int shortcut_id;

    public static w1c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-451302485 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (w1c) TLObject.TLdeserialize("businessGreetingMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessGreetingMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.recipients = TL_account.TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.no_activity_days = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451302485);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.recipients.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.no_activity_days);
    }
}
