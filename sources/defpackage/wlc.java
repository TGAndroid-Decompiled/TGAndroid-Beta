package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class wlc extends wjc {
    public boolean autoplay;
    int flags;
    public boolean loop;
    public boolean spoiler;
    public long video_id;

    @Override
    public final String getName() {
        return "pageBlockVideo";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.autoplay = TLObject.hasFlag(readInt32, 1);
        this.loop = TLObject.hasFlag(this.flags, 2);
        this.spoiler = TLObject.hasFlag(this.flags, 4);
        this.video_id = inputSerializedData.readInt64(z);
        this.caption = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2089805750);
        int flag = TLObject.setFlag(this.flags, 1, this.autoplay);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.loop);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.spoiler);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt64(this.video_id);
        this.caption.serializeToStream(outputSerializedData);
    }
}
