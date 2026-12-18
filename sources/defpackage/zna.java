package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zna {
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
    public final noa L;
    public final long a;
    public ArrayList b;
    public TLObject c;
    public TLObject d;
    public byte e;
    public String f;
    public TLRPC.PhotoSize g;
    public TLObject h;
    public TLRPC.PhotoSize i;
    public TLRPC.InputFile j;
    public boolean k;
    public String l;
    public ug7 m;
    public TLRPC.EncryptedChat n;
    public byc o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean[] s;
    public TLRPC.InputMedia t;
    public ArrayList u;
    public ArrayList v;
    public ArrayList w;
    public ArrayList x;
    public ArrayList y;
    public ArrayList z;

    public zna(noa noaVar, long j) {
        this.L = noaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, zna znaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = znaVar;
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
        int i = v18.L;
        noa noaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                ug7 ug7Var = (ug7) this.x.get(i2);
                noaVar.getMessagesStorage().Q0(ug7Var.r1 ? 1 : 0, ug7Var.k);
                TLRPC.Message message = ug7Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                noaVar.getNotificationCenter().k(i, Integer.valueOf(ug7Var.f1()));
                noaVar.c0(ug7Var.f1());
                noaVar.i0(ug7Var.f1(), this.H);
            }
            noaVar.a.remove("group_" + this.F);
        } else {
            sr7 messagesStorage = noaVar.getMessagesStorage();
            ug7 ug7Var2 = this.m;
            messagesStorage.Q0(ug7Var2.r1 ? 1 : 0, ug7Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            noaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.f1()));
            noaVar.c0(this.m.f1());
            noaVar.i0(this.m.f1(), this.H);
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
                    aoa aoaVar = (aoa) this.b.get(i);
                    TLObject tLObject = aoaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    noa noaVar = this.L;
                    if (z) {
                        noaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) aoaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        noaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, aoaVar.c, aoaVar.e, aoaVar.f, aoaVar.g, aoaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                noaVar.O(tL_messages_sendMedia, aoaVar.c, aoaVar.e, aoaVar.f, aoaVar.g, aoaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    noaVar.O(tL_messages_sendMedia2, aoaVar.c, aoaVar.e, aoaVar.f, aoaVar.g, aoaVar.i);
                                }
                            }
                        }
                        noaVar.M(tLObject, aoaVar.b, aoaVar.d, aoaVar.g, aoaVar.h, null, aoaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
