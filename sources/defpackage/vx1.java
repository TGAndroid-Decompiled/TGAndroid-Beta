package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vx1 implements qmc {
    public final byte a = 0;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final Object i;
    public final Object j;

    public vx1(xz1 xz1Var, Object obj, qu6 qu6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = xz1Var;
        this.b = obj;
        this.i = qu6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = z2;
        this.g = str;
        this.j = obj2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i = ChatActivityEnterView.U7;
                ax1 ax1Var = new ax1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (ta7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.f2(ax1Var)) {
                    ax1Var.run();
                    return;
                }
                return;
            default:
                xz1 xz1Var = (xz1) obj3;
                ax1 ax1Var2 = new ax1(xz1Var, this.b, (qu6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!xz1Var.a.f2(ax1Var2)) {
                    ax1Var2.run();
                    return;
                }
                return;
        }
    }

    public vx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, ta7 ta7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = ta7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
