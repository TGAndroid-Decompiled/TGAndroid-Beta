package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class zub extends tub {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-268435457);
        this.flags = readInt32;
        this.contacts = TLObject.hasFlag(readInt32, 1);
        this.non_contacts = TLObject.hasFlag(this.flags, 2);
        this.groups = TLObject.hasFlag(this.flags, 4);
        this.broadcasts = TLObject.hasFlag(this.flags, 8);
        this.bots = TLObject.hasFlag(this.flags, 16);
        this.exclude_muted = TLObject.hasFlag(this.flags, 2048);
        this.exclude_read = TLObject.hasFlag(this.flags, 4096);
        this.exclude_archived = TLObject.hasFlag(this.flags, 8192);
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
        this.exclude_peers = Vector.deserialize(inputSerializedData, new nkb((byte) 9), z);
    }
}
