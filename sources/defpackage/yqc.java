package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class yqc extends TLObject {
    public int flags;
    public tqc messages_notify_from;
    public tqc poll_votes_notify_from;
    public boolean show_previews;
    public fjc sound;
    public tqc stories_notify_from;

    @Override
    public final String getName() {
        return "reactionsNotifySettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.messages_notify_from = tqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stories_notify_from = tqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.poll_votes_notify_from = tqc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.show_previews = inputSerializedData.readBool(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1910827608);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.messages_notify_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.stories_notify_from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.poll_votes_notify_from.serializeToStream(outputSerializedData);
        }
        this.sound.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.show_previews);
    }
}
