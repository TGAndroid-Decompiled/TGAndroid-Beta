package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class whc extends fac {
    public static final int constructor = 2055212554;

    @Override
    public String getName() {
        return "messageService";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.out = TLObject.hasFlag(readInt32, 2);
        this.mentioned = TLObject.hasFlag(this.flags, 16);
        this.media_unread = TLObject.hasFlag(this.flags, 32);
        this.reactions_are_possible = TLObject.hasFlag(this.flags, 512);
        this.silent = TLObject.hasFlag(this.flags, 8192);
        this.post = TLObject.hasFlag(this.flags, 16384);
        this.legacy = TLObject.hasFlag(this.flags, 524288);
        this.id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 268435456)) {
            this.saved_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to = ihc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.action = gac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.reactions = ygc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2055212554);
        int flag = TLObject.setFlag(this.flags, 2, this.out);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.mentioned);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.media_unread);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.reactions_are_possible);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8192, this.silent);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 16384, this.post);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 524288, this.legacy);
        this.flags = flag7;
        outputSerializedData.writeInt32(flag7);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 256)) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        this.peer_id.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 268435456)) {
            this.saved_peer_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        this.action.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1048576)) {
            this.reactions.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
    }
}
