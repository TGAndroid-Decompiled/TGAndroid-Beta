package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class x6d {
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
    public ao1 l;
    public final ArrayList m = new ArrayList();

    public x6d(int i) {
        this.a = i;
    }

    public final void a() {
        ao1 ao1Var;
        if (!this.c) {
            this.c = true;
            if (!this.g) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.k, true);
            }
            if (!this.i && (ao1Var = this.l) != null) {
                ao1Var.run();
            }
        }
    }

    public final TLRPC.WebPage b() {
        TLRPC.WebPage webPage;
        if (!bna.s0 && (webPage = this.h) != null) {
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

    public final void d(vw0 vw0Var) {
        if (this.c) {
            return;
        }
        TLRPC.TL_webPage tL_webPage = this.j;
        if (tL_webPage != null) {
            z6d.o(tL_webPage);
            this.j = null;
        }
        this.i = false;
        this.d = vw0Var.getUrl();
        this.e = vw0Var.getProgress();
        this.f = vw0Var.b;
        ao1 ao1Var = this.l;
        if (ao1Var != null) {
            ao1Var.run();
        }
        this.l = z6d.e(vw0Var, new v6d(this, (byte) 1));
    }
}
