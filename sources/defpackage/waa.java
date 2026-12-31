package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class waa {
    public ArrayList A;
    public ArrayList B;
    public ArrayList C;
    public ArrayList D;
    public HashMap E;
    public long F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public Object K;
    public final hba L;
    public final long a;
    public ArrayList b;
    public TLMethod c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public k1c j;
    public boolean k;
    public String l;
    public z77 m;
    public TLRPC.EncryptedChat n;
    public bmf o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean[] s;
    public v2c t;
    public ArrayList u;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public ArrayList z;

    public waa(hba hbaVar, long j) {
        this.L = hbaVar;
        this.a = j;
    }

    public final void a(TLMethod tLMethod, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, waa waaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLMethod;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = waaVar;
        obj.f = arrayList3;
        obj.i = z;
        ArrayList arrayList4 = this.b;
        if (arrayList4 == null) {
            arrayList4 = new ArrayList();
            this.b = arrayList4;
        }
        arrayList4.add(obj);
    }

    public final void b(long j) {
        this.e = (byte) 4;
        this.F = j;
        this.x = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.y = new ArrayList();
        this.E = new HashMap();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.C = new ArrayList();
        this.D = new ArrayList();
    }

    public final void c() {
        byte b = this.e;
        int i = ws7.L;
        hba hbaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                z77 z77Var = (z77) this.x.get(i2);
                hbaVar.getMessagesStorage().S0(z77Var.r1 ? 1 : 0, z77Var.k);
                fac facVar = z77Var.k;
                facVar.send_state = 2;
                facVar.errorAllowedPriceStars = 0L;
                facVar.errorNewPriceStars = 0L;
                hbaVar.getNotificationCenter().k(i, Integer.valueOf(z77Var.j1()));
                hbaVar.c0(z77Var.j1());
                hbaVar.i0(z77Var.j1(), this.H);
            }
            hbaVar.a.remove("group_" + this.F);
        } else {
            wi7 messagesStorage = hbaVar.getMessagesStorage();
            z77 z77Var2 = this.m;
            messagesStorage.S0(z77Var2.r1 ? 1 : 0, z77Var2.k);
            fac facVar2 = this.m.k;
            facVar2.send_state = 2;
            facVar2.errorAllowedPriceStars = 0L;
            facVar2.errorNewPriceStars = 0L;
            hbaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.j1()));
            hbaVar.c0(this.m.j1());
            hbaVar.i0(this.m.j1(), this.H);
        }
        d();
    }

    public final void d() {
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            byte b = this.e;
            if (b == 4 || b == 0) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xaa xaaVar = (xaa) this.b.get(i);
                    TLMethod tLMethod = xaaVar.a;
                    boolean z = tLMethod instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    hba hbaVar = this.L;
                    if (z) {
                        hbaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) xaaVar.a, this);
                    } else if (tLMethod instanceof wee) {
                        hbaVar.O((wee) tLMethod, xaaVar.c, xaaVar.e, xaaVar.f, xaaVar.g, xaaVar.i);
                    } else {
                        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
                            if (tL_messages_sendMedia.media instanceof d3c) {
                                hbaVar.O(tL_messages_sendMedia, xaaVar.c, xaaVar.e, xaaVar.f, xaaVar.g, xaaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLMethod;
                                if (tL_messages_sendMedia2.media instanceof i3c) {
                                    hbaVar.O(tL_messages_sendMedia2, xaaVar.c, xaaVar.e, xaaVar.f, xaaVar.g, xaaVar.i);
                                }
                            }
                        }
                        hbaVar.M(tLMethod, xaaVar.b, xaaVar.d, xaaVar.g, xaaVar.h, null, xaaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
