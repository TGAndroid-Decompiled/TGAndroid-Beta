package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zqc extends lqc {
    public boolean can_stop;
    private int flags;
    public boolean keep_on_stop;
    public long random_id;
    public TLRPC.TL_textWithEntities text;

    @Override
    public final String getName() {
        return "sendMessageTextDraftAction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_stop = TLObject.hasFlag(readInt32, 1);
        this.keep_on_stop = TLObject.hasFlag(this.flags, 2);
        this.random_id = inputSerializedData.readInt64(z);
        this.text = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(909162586);
        int flag = TLObject.setFlag(this.flags, 1, this.can_stop);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.keep_on_stop);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.random_id);
        this.text.serializeToStream(outputSerializedData);
    }
}
