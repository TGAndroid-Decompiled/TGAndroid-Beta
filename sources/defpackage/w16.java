package defpackage;
public final class w16 implements mv3 {
    public final String a;
    public final int b;
    public final i18 c;
    public final ae1 d;
    public v5c e;
    public String f;
    public np4 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public w16(String str, int i) {
        this.a = str;
        this.b = i;
        i18 i18Var = new i18(1024);
        this.c = i18Var;
        byte[] bArr = i18Var.a;
        this.d = new ae1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    @Override
    public final void b(defpackage.i18 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w16.b(i18):void");
    }

    @Override
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.e = r84Var.e0(iacVar.d, 1);
        iacVar.b();
        this.f = iacVar.e;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }
}
