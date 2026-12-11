package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wa5 implements xa5 {
    public final boolean[] a;
    public final f9d b;

    public wa5(boolean[] zArr, f9d f9dVar) {
        this.a = zArr;
        this.b = f9dVar;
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
        f9d f9dVar = this.b;
        f9dVar.b.b(4, null, f9dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        f9d f9dVar = this.b;
        j9d.x(f9dVar.a, f9dVar.b, f9dVar.c, widgetQueryType, f9dVar.d);
    }
}
