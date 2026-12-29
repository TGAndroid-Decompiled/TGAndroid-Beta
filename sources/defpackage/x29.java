package defpackage;

import j$.util.Comparator$CC;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x29 {
    public final int a;
    public boolean b;
    public boolean c;
    public int e;
    public long f;
    public int g;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public x29(int i) {
        this.a = i;
    }

    public final void a() {
        int i = 0;
        this.b = false;
        this.c = true;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        arrayList.clear();
    }

    public final void b(l2d l2dVar) {
        ArrayList arrayList = this.d;
        if (l2dVar != null && (l2dVar.flags2 & 64) != 0) {
            long j = l2dVar.personal_channel_id;
            int i = l2dVar.personal_channel_message;
            if (this.c || this.b) {
                if (this.f == j && this.g == i) {
                    return;
                }
                this.c = false;
                arrayList.clear();
            }
            int i2 = this.e + 1;
            this.e = i2;
            this.b = true;
            this.f = j;
            this.g = i;
            int i3 = this.a;
            long e = t9f.h(i3).e();
            cn7 c0 = cn7.c0(i3);
            c0.a.b(new hh7(this, i, c0, j, e, i2));
            return;
        }
        this.e++;
        this.c = true;
        arrayList.clear();
        a();
    }

    public final void c(TLObject tLObject, cn7 cn7Var, long j, int i, ArrayList arrayList) {
        if (tLObject instanceof ifd) {
            ifd ifdVar = (ifd) tLObject;
            int i2 = this.a;
            mk7.w1(i2).o4(ifdVar.users, false);
            mk7.w1(i2).h4(ifdVar.chats, false);
            cn7Var.s1(ifdVar.users, ifdVar.chats, true, true);
            cn7Var.n1(3, 0, 0, -j, 0L, ifdVar, false);
            if (i == this.e && !ifdVar.messages.isEmpty()) {
                ArrayList arrayList2 = this.d;
                arrayList2.clear();
                Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 10)));
                TLRPC.Message message = (TLRPC.Message) h50.g(1, ifdVar.messages);
                long j2 = message.grouped_id;
                if (j2 != 0) {
                    ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.Message message2 = arrayList3.get(i3);
                        i3++;
                        TLRPC.Message message3 = message2;
                        if (message3.grouped_id == j2) {
                            arrayList2.add(new dc7(i2, message3, false, true));
                        }
                    }
                } else {
                    arrayList2.add(new dc7(i2, message, false, true));
                }
                if (!arrayList2.isEmpty()) {
                    a();
                }
            }
        } else if (i != this.e) {
        } else {
            a();
        }
    }

    public final void d(int i, int i2, long j, cn7 cn7Var, ArrayList arrayList) {
        if (i != this.e) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        int i3 = this.a;
        if (!isEmpty) {
            ArrayList arrayList2 = this.d;
            arrayList2.clear();
            Collections.sort(arrayList, Comparator$CC.comparingInt(new tn((byte) 9)));
            TLRPC.Message message = (TLRPC.Message) arrayList.get(arrayList.size() - 1);
            long j2 = message.grouped_id;
            if (j2 != 0) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (message2.grouped_id == j2) {
                        arrayList2.add(new dc7(i3, message2, false, true));
                    }
                }
            } else {
                arrayList2.add(new dc7(i3, message, false, true));
            }
            if (!arrayList2.isEmpty()) {
                a();
                return;
            }
        }
        std stdVar = new std();
        stdVar.channel = mk7.w1(i3).j1(j);
        for (int i5 = 10; i5 >= 0; i5--) {
            int i6 = i2 - i5;
            if (i6 >= 0) {
                stdVar.id.add(mk7.l1(i6));
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(stdVar, new zg7(this, cn7Var, j, i, arrayList));
    }
}
