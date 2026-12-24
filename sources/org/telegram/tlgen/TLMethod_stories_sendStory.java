package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
public class TLMethod_stories_sendStory extends TLMethod<TLRPC.Updates> {
    public ArrayList<Integer> albums;
    public String caption;
    public int flags;
    public TLRPC.InputPeer fwd_from_id;
    public int fwd_from_story;
    public boolean fwd_modified;
    public TLRPC.InputMedia media;
    public TLRPC.InputDocument music;
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public int period;
    public boolean pinned;
    public long random_id;
    public ArrayList<TL_stories.MediaArea> media_areas = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public ArrayList<TLRPC.InputPrivacyRule> privacy_rules = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(-1885443944);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.noforwards);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.fwd_modified);
        this.flags = flag3;
        boolean z3 = false;
        if (this.caption != null) {
            z = true;
        } else {
            z = false;
        }
        int flag4 = TLObject.setFlag(flag3, 1, z);
        this.flags = flag4;
        if (this.albums != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 256, z2);
        this.flags = flag5;
        if (this.music != null) {
            z3 = true;
        }
        int flag6 = TLObject.setFlag(flag5, 512, z3);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.peer.serializeToStream(outputSerializedData);
        this.media.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 32)) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        Vector.serialize(outputSerializedData, this.privacy_rules);
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.period);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.fwd_from_id.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.fwd_from_story);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            Vector.serializeInt(outputSerializedData, this.albums);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.music.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
