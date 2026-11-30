package defpackage;

import java.util.ArrayList;
public final class zs2 extends u1d {
    public final byte b;

    public zs2(String str, o1d o1dVar, int i, byte b) {
        super(str, o1dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        o1d o1dVar = this.a;
        switch (b) {
            case 0:
                try {
                    o1dVar.b();
                    return;
                } catch (p1d e) {
                    si4 si4Var = o1dVar.d;
                    si4Var.d(e);
                    ArrayList arrayList = (ArrayList) si4Var.s();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        p45 p45Var = (p45) obj;
                        try {
                            try {
                                gl.d3(new kq6(p45Var.c, (o1d) si4Var.b, p45Var.a, "connect error: ".concat(q45.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            p45Var.getClass();
                        }
                    }
                    return;
                }
            default:
                o1dVar.d();
                return;
        }
    }
}
