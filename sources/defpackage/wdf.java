package defpackage;
public final class wdf implements iz7 {
    public static final wdf a = new Object();
    public static final se4 b = new se4("isForegroundConfidenceMaskEnabled", o40.o(n4c.p(byd.class, new wvd(1))));
    public static final se4 c = new se4("isForegroundBitmapEnabled", o40.o(n4c.p(byd.class, new wvd(2))));
    public static final se4 d = new se4("isMultipleSubjectsEnabled", o40.o(n4c.p(byd.class, new wvd(3))));
    public static final se4 e = new se4("isSubjectConfidenceMaskEnabled", o40.o(n4c.p(byd.class, new wvd(4))));
    public static final se4 f = new se4("isSubjectBitmapEnabled", o40.o(n4c.p(byd.class, new wvd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        isf isfVar = (isf) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, isfVar.a);
        jz7Var.a(c, isfVar.b);
        jz7Var.a(d, isfVar.c);
        jz7Var.a(e, isfVar.d);
        jz7Var.a(f, isfVar.e);
    }
}
