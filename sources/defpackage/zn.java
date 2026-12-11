package defpackage;

import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PasskeysActivity;
public final class zn implements fo, lj0, ud, qk7, sv2, kt5, h69, oe9 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public zn(int i, ju1 ju1Var, iq5 iq5Var, lt5 lt5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = ju1Var;
        this.b = iq5Var;
        this.e = lt5Var;
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final ju1 ju1Var = (ju1) this.d;
        final iq5 iq5Var = (iq5) this.b;
        final lt5 lt5Var = (lt5) this.e;
        final int i = this.c;
        am.f3(new Runnable() {
            @Override
            public final void run() {
                TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                TLRPC.InputFile inputFile3 = TLRPC.InputFile.this;
                if (inputFile3 != null) {
                    tL_photos_uploadProfilePhoto.file = inputFile3;
                    tL_photos_uploadProfilePhoto.flags |= 1;
                }
                TLRPC.InputFile inputFile4 = inputFile2;
                if (inputFile4 != null) {
                    tL_photos_uploadProfilePhoto.video = inputFile4;
                    int i2 = tL_photos_uploadProfilePhoto.flags;
                    tL_photos_uploadProfilePhoto.video_start_ts = d;
                    tL_photos_uploadProfilePhoto.flags = i2 | 6;
                }
                TLRPC.VideoSize videoSize2 = videoSize;
                if (videoSize2 != null) {
                    tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                    tL_photos_uploadProfilePhoto.flags |= 16;
                }
                int i3 = i;
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new nv0(i3, photoSize2, photoSize, ju1Var, iq5Var, (byte) 9));
                lt5Var.i();
            }
        });
    }

    @Override
    public final void a(qj0 qj0Var, List list) {
        am.f3(new nf(qj0Var, (e) this.d, list, this.c, (oj0) this.b, (lt8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        jq jqVar = (jq) this.d;
        ((f57) obj).O(jqVar.b, (b57) jqVar.c, (dg6) this.b, (qy6) this.e, this.c);
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        xkc xkcVar = (xkc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ow8 ow8Var = (ow8) it.next();
            lw8 a = ow8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(ow8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        am.f3(new po0(chat, this.c, arrayList, xkcVar, (byte) 0));
    }

    @Override
    public final void c(CharSequence charSequence) {
        ho hoVar = (ho) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = hoVar.j(this.c - ((int) Math.ceil(Math.min(hoVar.d, hoVar.j))), charSequence);
        eo eoVar = new eo(hoVar, j, hoVar.d, arrayList.size());
        eo eoVar2 = new eo(hoVar, j, hoVar.j, arrayList2.size());
        arrayList2.add(eoVar);
        arrayList.add(eoVar2);
        float f = hoVar.d;
        float f2 = eoVar.f;
        hoVar.d = f + f2;
        hoVar.j += f2;
        hoVar.f(eoVar);
        hoVar.g(eoVar2);
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        d4a d4aVar = (d4a) this.d;
        e eVar = (e) this.b;
        ewb ewbVar = (ewb) this.e;
        ArrayList arrayList = d4aVar.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (djc.h(i3).p()) {
                if (!djc.h(i3).p()) {
                    new os8(eVar, 24, true).show();
                    return true;
                }
                b4a b4aVar = ((c4a) view).a;
                if (b4aVar != null) {
                    b4aVar.p();
                }
                a4a a4aVar = (a4a) arrayList.get(i);
                uz5 K = uz5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(a4aVar.c)) {
                    i2 = 2131745537;
                } else {
                    i2 = 2131745525;
                }
                K.b(2131231909, jh6.M0(i2, null), new p96(d4aVar, i3, a4aVar, ewbVar, (byte) 28), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f(boolean z) {
        boolean z2;
        int i;
        am3 am3Var = (am3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView w3 = am3Var.w3();
        int i2 = this.c;
        if (w3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            w3.n(arrayList2, i, null, null, new ij3(am3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        am3Var.A3(z2);
    }

    @Override
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void p(ce ceVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final vf1 vf1Var = (vf1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                eg1 eg1Var = vf1Var.a;
                long j = eg1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = li7.s1(eg1.a0(eg1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = eg1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        am.f3(new uf1(vf1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                eg1Var.x.add(tL_username.username);
                ((ag1) view).setLoading(true);
                return;
            case 3:
                e43 e43Var = (e43) obj3;
                l61 l61Var = (l61) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new c43(e43Var, l61Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                era eraVar = (era) obj3;
                ca7 ca7Var = (ca7) obj;
                ce[] ceVarArr = {new ce(3, (ewb) obj2, eraVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) ca7Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = li7.s1(i4).j1(eraVar.m1);
                tL_messages_editMessage.id = ca7Var.f1();
                tL_messages_editMessage.flags |= 16384;
                am.g3(new xna(ceVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new ei(eraVar, ceVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).d0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    public zn(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public zn(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public zn(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public zn(ArrayList arrayList, TLRPC.Chat chat, int i, xkc xkcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = xkcVar;
    }

    @Override
    public final void J(float f) {
    }

    @Override
    public final void U() {
    }

    @Override
    public final void P(boolean z, boolean z2) {
    }
}
