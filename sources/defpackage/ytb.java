package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ytb extends TLObject {
    private int flags;
    public boolean offline_only;
    public iub recipients;
    public ztb schedule;
    public int shortcut_id;

    public static ytb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (-283809188 != i) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        return (ytb) TLObject.TLdeserialize("businessAwayMessage", tLObject, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "businessAwayMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        iub iubVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.offline_only = TLObject.hasFlag(readInt32, 1);
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.schedule = ztb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (554733559 != readInt322) {
            iubVar = null;
        } else {
            iubVar = new iub();
        }
        this.recipients = (iub) TLObject.TLdeserialize("businessRecipients", iubVar, inputSerializedData, readInt322, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-283809188);
        int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.schedule.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
