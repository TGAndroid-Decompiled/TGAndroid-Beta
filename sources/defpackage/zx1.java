package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zx1 implements glc {
    public final byte a = 1;
    public final Object b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final Object i;
    public final Object j;

    public zx1(b02 b02Var, Object obj, hu6 hu6Var, boolean z, int i, int i2, boolean z2, String str, Object obj2) {
        this.h = b02Var;
        this.b = obj;
        this.i = hu6Var;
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
                int i = ChatActivityEnterView.W7;
                dx1 dx1Var = new dx1(chatActivityEnterView, (TLRPC.Document) obj2, this.g, (la7) this.j, this.c, this.d, this.e, this.b, (Long) obj, this.f);
                if (!chatActivityEnterView.f2(dx1Var)) {
                    dx1Var.run();
                    return;
                }
                return;
            default:
                b02 b02Var = (b02) obj3;
                dx1 dx1Var2 = new dx1(b02Var, this.b, (hu6) obj2, this.c, this.d, this.e, this.f, (Long) obj, this.g, this.j);
                if (!b02Var.a.f2(dx1Var2)) {
                    dx1Var2.run();
                    return;
                }
                return;
        }
    }

    public zx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, la7 la7Var, boolean z, int i, int i2, Object obj, boolean z2) {
        this.h = chatActivityEnterView;
        this.i = document;
        this.g = str;
        this.j = la7Var;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = obj;
        this.f = z2;
    }
}
