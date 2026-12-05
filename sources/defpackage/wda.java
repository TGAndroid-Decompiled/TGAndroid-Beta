package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wda {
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
    public final kea L;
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
    public e97 m;
    public TLRPC.EncryptedChat n;
    public emc o;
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

    public wda(kea keaVar, long j) {
        this.L = keaVar;
        this.a = j;
    }

    public final void a(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, wda wdaVar, boolean z) {
        ?? obj = new Object();
        obj.a = tLObject;
        obj.c = arrayList;
        obj.e = arrayList2;
        obj.g = wdaVar;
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
        int i = rt7.L;
        kea keaVar = this.L;
        if (b == 4) {
            for (int i2 = 0; i2 < this.x.size(); i2++) {
                e97 e97Var = (e97) this.x.get(i2);
                keaVar.getMessagesStorage().O0(e97Var.r1 ? 1 : 0, e97Var.k);
                TLRPC.Message message = e97Var.k;
                message.send_state = 2;
                message.errorAllowedPriceStars = 0L;
                message.errorNewPriceStars = 0L;
                keaVar.getNotificationCenter().k(i, Integer.valueOf(e97Var.f1()));
                keaVar.c0(e97Var.f1());
                keaVar.i0(e97Var.f1(), this.H);
            }
            keaVar.a.remove("group_" + this.F);
        } else {
            ak7 messagesStorage = keaVar.getMessagesStorage();
            e97 e97Var2 = this.m;
            messagesStorage.O0(e97Var2.r1 ? 1 : 0, e97Var2.k);
            TLRPC.Message message2 = this.m.k;
            message2.send_state = 2;
            message2.errorAllowedPriceStars = 0L;
            message2.errorNewPriceStars = 0L;
            keaVar.getNotificationCenter().k(i, Integer.valueOf(this.m.f1()));
            keaVar.c0(this.m.f1());
            keaVar.i0(this.m.f1(), this.H);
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
                    xda xdaVar = (xda) this.b.get(i);
                    TLObject tLObject = xdaVar.a;
                    boolean z = tLObject instanceof TLRPC.TL_messages_sendEncryptedMultiMedia;
                    kea keaVar = this.L;
                    if (z) {
                        keaVar.getSecretChatHelper().k((TLRPC.TL_messages_sendEncryptedMultiMedia) xdaVar.a, this);
                    } else if (tLObject instanceof TLRPC.TL_messages_sendMultiMedia) {
                        keaVar.O((TLRPC.TL_messages_sendMultiMedia) tLObject, xdaVar.c, xdaVar.e, xdaVar.f, xdaVar.g, xdaVar.i);
                    } else {
                        if (tLObject instanceof TLRPC.TL_messages_sendMedia) {
                            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLObject;
                            if (tL_messages_sendMedia.media instanceof TLRPC.TL_inputMediaPaidMedia) {
                                keaVar.O(tL_messages_sendMedia, xdaVar.c, xdaVar.e, xdaVar.f, xdaVar.g, xdaVar.i);
                            } else {
                                TLRPC.TL_messages_sendMedia tL_messages_sendMedia2 = (TLRPC.TL_messages_sendMedia) tLObject;
                                if (tL_messages_sendMedia2.media instanceof TLRPC.TL_inputMediaPoll) {
                                    keaVar.O(tL_messages_sendMedia2, xdaVar.c, xdaVar.e, xdaVar.f, xdaVar.g, xdaVar.i);
                                }
                            }
                        }
                        keaVar.M(tLObject, xdaVar.b, xdaVar.d, xdaVar.g, xdaVar.h, null, xdaVar.i);
                    }
                }
                this.b = null;
            }
        }
    }
}
