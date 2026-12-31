package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class wub extends uub {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-268435457);
        this.flags = readInt32;
        this.has_my_invites = TLObject.hasFlag(readInt32, 67108864);
        this.id = inputSerializedData.readInt32(z);
        this.title = toe.a(inputSerializedData.readString(z));
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.emoticon = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 134217728)) {
            this.color = inputSerializedData.readInt32(z);
        }
        this.pinned_peers = Vector.deserialize(inputSerializedData, new nkb((byte) 9), z);
        this.include_peers = Vector.deserialize(inputSerializedData, new nkb((byte) 9), z);
    }
}
