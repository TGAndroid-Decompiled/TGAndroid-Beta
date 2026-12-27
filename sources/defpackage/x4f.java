package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class x4f {
    public final int a;
    public boolean b;
    public boolean c;
    public String d;
    public float e;
    public boolean f;
    public boolean g;
    public TLRPC.WebPage h;
    public boolean i;
    public TLRPC.TL_webPage j;
    public int k;
    public jp1 l;
    public final ArrayList m = new ArrayList();

    public x4f(int i) {
        this.a = i;
    }

    public final void a() {
        jp1 jp1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (jp1Var = this.l) != null) {
                jp1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!pxa.r0 && (webPage = this.h) != null) {
            return webPage;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            return tL_webPage;
        }
        return null;
    }

    public final void c() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }

    public final void d(cy0 cy0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            z4f.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = cy0Var.getUrl();
        this.e = cy0Var.getProgress();
        this.f = cy0Var.b;
        jp1 jp1Var = this.l;
        if (jp1Var != null) {
            jp1Var.run();
        }
        this.l = z4f.e(cy0Var, new w4f(this, (byte) 1));
    }
}
