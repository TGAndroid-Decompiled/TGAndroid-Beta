package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class zob extends fpb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public zob(int i, long j, String str, rob robVar) {
        super(i, j, 4, -1, robVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        int i = this.c;
        tLMethod.bot = kq7.w1(i).s1(this.d);
        tLMethod.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            vh7 f = f(num.intValue());
            if (f != null) {
                tLMethod.order.add(kq7.u5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                } else if (kq7.t0(vh7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && vh7Var.i1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(vh7Var.i1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        fxc fxcVar = new fxc();
        int i3 = this.c;
        fxcVar.bot = kq7.w1(i3).s1(this.d);
        fxcVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fxcVar.media.add(kq7.u5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(fxcVar, null);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, q1c q1cVar) {
        ArrayList arrayList;
        vh7 vh7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i < arrayList.size()) {
                vh7Var = (vh7) arrayList.get(i);
                if (inputMedia != null && (storyItem = vh7Var.l) != null && (messageMedia = storyItem.media) != null) {
                    if (inputMedia instanceof TLRPC.TL_inputMediaPhoto) {
                        TLRPC.Photo photo = messageMedia.photo;
                        if (photo != null && photo.id == ((TLRPC.TL_inputMediaPhoto) inputMedia).id.id) {
                            break;
                        }
                    } else if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && (document = messageMedia.document) != null && document.id == ((TLRPC.TL_inputMediaDocument) inputMedia).id.id) {
                        break;
                    }
                }
                i++;
            } else {
                vh7Var = null;
                i = 0;
                break;
            }
        }
        ArrayList arrayList2 = this.H;
        if (vh7Var != null) {
            arrayList.remove(vh7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        vh7 vh7Var2 = new vh7(this.c, new xob(this, this.d, q1cVar));
        TLRPC.Message message = vh7Var2.k;
        if (vh7Var == null) {
            i1 = this.I;
            this.I = i1 + 1;
        } else {
            i1 = vh7Var.i1();
        }
        message.id = i1;
        vh7Var2.l.id = i1;
        vh7Var2.j = this;
        vh7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(vh7Var2.i1()));
        arrayList.add(i, vh7Var2);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    public final boolean H(Runnable runnable) {
        TLMethod<?> tLMethod;
        if (!this.C && !this.D) {
            long j = this.d;
            String str = this.E;
            int i = this.c;
            if (str != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = kq7.w1(i).s1(j);
                tLMethod2.lang_code = str;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.bot = kq7.w1(i).s1(j);
                tLMethod = tLMethod3;
            }
            this.C = true;
            this.F = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new x3b(this, runnable, (byte) 13));
            return true;
        }
        return false;
    }

    public final void I(q1c q1cVar) {
        vh7 vh7Var = new vh7(this.c, new xob(this, this.d, q1cVar));
        TLRPC.Message message = vh7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        vh7Var.l.id = i;
        vh7Var.j = this;
        vh7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(vh7Var.i1()));
        this.i.add(0, vh7Var);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    @Override
    public final vh7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 < arrayList.size()) {
                if (((vh7) arrayList.get(i2)).i1() == i) {
                    return (vh7) arrayList.get(i2);
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    @Override
    public final int g() {
        return this.i.size();
    }

    @Override
    public final ArrayList h() {
        return this.H;
    }

    @Override
    public final int i() {
        return this.i.size();
    }

    @Override
    public final boolean k() {
        return this.C;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override
    public final boolean r(int i) {
        return false;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void x() {
    }
}
