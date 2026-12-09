package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xa5 implements ya5 {
    public final boolean[] a;
    public final o9d b;

    public xa5(boolean[] zArr, o9d o9dVar) {
        this.a = zArr;
        this.b = o9dVar;
    }

    @Override
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        o9d o9dVar = this.b;
        o9dVar.b.b(4, null, o9dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        o9d o9dVar = this.b;
        s9d.x(o9dVar.a, o9dVar.b, o9dVar.c, widgetQueryType, o9dVar.d);
    }
}
