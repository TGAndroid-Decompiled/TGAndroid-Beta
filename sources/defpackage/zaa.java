package defpackage;
public class zaa extends b2 implements s13 {
    public final v03 e;

    public zaa(v03 v03Var, i13 i13Var) {
        super(i13Var, true);
        this.e = v03Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public void f(Object obj) {
        hd8.b(wbf.a(this.e), hze.a(obj));
    }

    @Override
    public void g(Object obj) {
        this.e.resumeWith(hze.a(obj));
    }

    @Override
    public final s13 getCallerFrame() {
        v03 v03Var = this.e;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }
}
