package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wzb extends TLObject {
    private int flags;
    public boolean offline_only;
    public b0c recipients;
    public fnb schedule;
    public int shortcut_id;

    @Override
    public final String getName() {
        return "inputBusinessAwayMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        b0c b0cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.offline_only = TLObject.hasFlag(readInt32, 1);
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.schedule = fnb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (1871393450 != readInt322) {
            b0cVar = null;
        } else {
            b0cVar = new b0c();
        }
        this.recipients = (b0c) TLObject.TLdeserialize("inputBusinessRecipients", b0cVar, inputSerializedData, readInt322, z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2094959136);
        int flag = TLObject.setFlag(this.flags, 1, this.offline_only);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.schedule.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
