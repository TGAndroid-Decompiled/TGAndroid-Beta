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
public final class zm implements en, ci0, ed, jg7, xt2, xo5, n09, b99 {
    public final byte a;
    public final Object b;
    public final int c;
    public final Object d;
    public final Object e;

    public zm(int i, et1 et1Var, vl5 vl5Var, yo5 yo5Var) {
        this.a = (byte) 7;
        this.c = i;
        this.d = et1Var;
        this.b = vl5Var;
        this.e = yo5Var;
    }

    @Override
    public final void A(boolean z) {
        boolean z2;
        int i;
        dk3 dk3Var = (dk3) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        HashSet hashSet = (HashSet) this.e;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        UndoView v3 = dk3Var.v3();
        int i2 = this.c;
        if (v3 != null) {
            if (i2 == 102) {
                i = 27;
            } else {
                i = 26;
            }
            v3.n(arrayList2, i, null, null, new jh3(dk3Var, i2, arrayList2, z, hashSet), null);
        }
        if (i2 == 103) {
            z2 = true;
        } else {
            z2 = false;
        }
        dk3Var.z3(z2);
    }

    @Override
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, boolean z, final TLRPC.VideoSize videoSize) {
        final et1 et1Var = (et1) this.d;
        final vl5 vl5Var = (vl5) this.b;
        final yo5 yo5Var = (yo5) this.e;
        final int i = this.c;
        gl.d3(new Runnable() {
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
                ConnectionsManager.getInstance(i3).sendRequest(tL_photos_uploadProfilePhoto, new eu0(i3, photoSize2, photoSize, et1Var, vl5Var, (byte) 9));
                yo5Var.i();
            }
        });
    }

    @Override
    public final void a(gi0 gi0Var, List list) {
        gl.d3(new se(gi0Var, (e) this.d, list, this.c, (bnd) this.b, (yn8) this.e, (byte) 10));
    }

    @Override
    public final void accept(Object obj) {
        kp kpVar = (kp) this.d;
        ((d17) obj).O(kpVar.b, (z07) kpVar.c, (nb6) this.b, (nu6) this.e, this.c);
    }

    @Override
    public final void b(gi0 gi0Var, List list) {
        ArrayList arrayList = (ArrayList) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        gfc gfcVar = (gfc) this.e;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cr8 cr8Var = (cr8) it.next();
            zq8 a = cr8Var.a();
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) obj;
                    String str = tL_premiumGiftCodeOption.store_product;
                    if (str != null && str.equals(cr8Var.c)) {
                        tL_premiumGiftCodeOption.amount = (long) (Math.pow(10.0d, di0.h().g(tL_premiumGiftCodeOption.currency)) * (a.b / 1000000.0d));
                        tL_premiumGiftCodeOption.currency = a.c;
                        break;
                    }
                }
            }
        }
        gl.d3(new gn0(chat, this.c, arrayList, gfcVar, (byte) 0));
    }

    @Override
    public final void c(CharSequence charSequence) {
        gn gnVar = (gn) this.d;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.e;
        StaticLayout j = gnVar.j(this.c - ((int) Math.ceil(Math.min(gnVar.d, gnVar.j))), charSequence);
        dn dnVar = new dn(gnVar, j, gnVar.d, arrayList.size());
        dn dnVar2 = new dn(gnVar, j, gnVar.j, arrayList2.size());
        arrayList2.add(dnVar);
        arrayList.add(dnVar2);
        float f = gnVar.d;
        float f2 = dnVar.f;
        gnVar.d = f + f2;
        gnVar.j += f2;
        gnVar.f(dnVar);
        gnVar.g(dnVar2);
    }

    @Override
    public final boolean e(int i, View view) {
        int i2;
        zy9 zy9Var = (zy9) this.d;
        e eVar = (e) this.b;
        kqb kqbVar = (kqb) this.e;
        ArrayList arrayList = zy9Var.r;
        if (i >= 0 && i < arrayList.size()) {
            int i3 = this.c;
            if (pdc.h(i3).p()) {
                if (!pdc.h(i3).p()) {
                    new an8(eVar, 24, true).show();
                    return true;
                }
                xy9 xy9Var = ((yy9) view).a;
                if (xy9Var != null) {
                    xy9Var.p();
                }
                wy9 wy9Var = (wy9) arrayList.get(i);
                gv5 K = gv5.K(eVar, view);
                K.i = (byte) 3;
                if (TextUtils.isEmpty(wy9Var.c)) {
                    i2 = 2131745601;
                } else {
                    i2 = 2131745589;
                }
                K.b(2131231908, sc6.M0(i2, null), new a56(zy9Var, i3, wy9Var, kqbVar, (byte) 24), false);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final void w(hd hdVar, int i) {
        TL_bots.toggleUsername toggleusername;
        byte b = this.a;
        int i2 = this.c;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 2:
                final oe1 oe1Var = (oe1) obj3;
                final TLRPC.TL_username tL_username = (TLRPC.TL_username) obj2;
                View view = (View) obj;
                final boolean z = tL_username.active;
                final String str = tL_username.username;
                final boolean z2 = !z;
                xe1 xe1Var = oe1Var.a;
                long j = xe1Var.y;
                if (j == 0) {
                    TL_account.toggleUsername toggleusername2 = new TL_account.toggleUsername();
                    toggleusername2.username = str;
                    toggleusername2.active = z2;
                    toggleusername = toggleusername2;
                } else {
                    TL_bots.toggleUsername toggleusername3 = new TL_bots.toggleUsername();
                    toggleusername3.bot = ce7.s1(xe1.X(xe1Var)).o1(j);
                    toggleusername3.username = str;
                    toggleusername3.active = z2;
                    toggleusername = toggleusername3;
                }
                ConnectionsManager connectionsManager = xe1Var.getConnectionsManager();
                final int i3 = this.c;
                connectionsManager.sendRequest(toggleusername, new RequestDelegate() {
                    @Override
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        gl.d3(new ne1(oe1.this, str, tLObject, i3, z2, tL_error, tL_username, z));
                    }
                });
                xe1Var.x.add(tL_username.username);
                ((te1) view).setLoading(true);
                return;
            case 3:
                h23 h23Var = (h23) obj3;
                d51 d51Var = (d51) obj2;
                TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = (TL_phone.getGroupCallStreamRtmpUrl) obj;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    getgroupcallstreamrtmpurl.revoke = true;
                    ConnectionsManager.getInstance(i2).sendRequest(getgroupcallstreamrtmpurl, new f23(h23Var, d51Var, (byte) 1));
                    return;
                }
                return;
            case 4:
            case 5:
            default:
                sla slaVar = (sla) obj3;
                y57 y57Var = (y57) obj;
                hd[] hdVarArr = {new hd(3, (kqb) obj2, slaVar.getContext())};
                TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
                TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_inputMediaPoll.poll = tL_poll;
                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) y57Var.k.media).poll;
                tL_poll.id = poll.id;
                tL_poll.question = poll.question;
                tL_poll.answers = poll.answers;
                tL_poll.closed = true;
                tL_messages_editMessage.media = tL_inputMediaPoll;
                int i4 = this.c;
                tL_messages_editMessage.peer = ce7.s1(i4).j1(slaVar.m1);
                tL_messages_editMessage.id = y57Var.e1();
                tL_messages_editMessage.flags |= 16384;
                gl.e3(new kia(hdVarArr, i4, ConnectionsManager.getInstance(i4).sendRequest(tL_messages_editMessage, new kh(slaVar, hdVarArr, i4, tL_messages_editMessage, (byte) 9)), (byte) 1), 500L);
                return;
            case 6:
                ((PasskeysActivity) obj3).a0((TL_account.Passkey) obj2, (String) obj, i2);
                return;
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    public zm(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = obj2;
        this.e = obj3;
    }

    public zm(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = i;
        this.e = obj3;
    }

    public zm(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = i;
    }

    public zm(ArrayList arrayList, TLRPC.Chat chat, int i, gfc gfcVar) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = chat;
        this.c = i;
        this.e = gfcVar;
    }

    @Override
    public final void S() {
    }

    @Override
    public final void G(float f) {
    }

    @Override
    public final void N(boolean z, boolean z2) {
    }
}
