package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class z1c extends TLObject {
    public boolean ban;
    public boolean delete;
    public boolean demote;
    public boolean edit;
    public boolean edit_rank;
    private int flags;
    public boolean forums;
    public boolean group_call;
    public boolean info;
    public boolean invite;
    public boolean invites;
    public boolean join;
    public boolean kick;
    public boolean leave;
    public boolean pinned;
    public boolean promote;
    public boolean send;
    public boolean settings;
    public boolean sub_extend;
    public boolean unban;
    public boolean unkick;

    @Override
    public final String getName() {
        return "channelAdminLogEventsFilter";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.join = TLObject.hasFlag(readInt32, 1);
        this.leave = TLObject.hasFlag(this.flags, 2);
        this.invite = TLObject.hasFlag(this.flags, 4);
        this.ban = TLObject.hasFlag(this.flags, 8);
        this.unban = TLObject.hasFlag(this.flags, 16);
        this.kick = TLObject.hasFlag(this.flags, 32);
        this.unkick = TLObject.hasFlag(this.flags, 64);
        this.promote = TLObject.hasFlag(this.flags, 128);
        this.demote = TLObject.hasFlag(this.flags, 256);
        this.info = TLObject.hasFlag(this.flags, 512);
        this.settings = TLObject.hasFlag(this.flags, 1024);
        this.pinned = TLObject.hasFlag(this.flags, 2048);
        this.edit = TLObject.hasFlag(this.flags, 4096);
        this.delete = TLObject.hasFlag(this.flags, 8192);
        this.group_call = TLObject.hasFlag(this.flags, 16384);
        this.invites = TLObject.hasFlag(this.flags, 32768);
        this.send = TLObject.hasFlag(this.flags, 65536);
        this.forums = TLObject.hasFlag(this.flags, 131072);
        this.sub_extend = TLObject.hasFlag(this.flags, 262144);
        this.edit_rank = TLObject.hasFlag(this.flags, 524288);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-368018716);
        int flag = TLObject.setFlag(this.flags, 1, this.join);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.leave);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.invite);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.ban);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.unban);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.kick);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.unkick);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.promote);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 256, this.demote);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 512, this.info);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, 1024, this.settings);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, 2048, this.pinned);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, 4096, this.edit);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 8192, this.delete);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, 16384, this.group_call);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 32768, this.invites);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, 65536, this.send);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 131072, this.forums);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, 262144, this.sub_extend);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, 524288, this.edit_rank);
        this.flags = flag20;
        outputSerializedData.writeInt32(flag20);
    }
}
