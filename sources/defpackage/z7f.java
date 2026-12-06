package defpackage;
public final class z7f implements nx7 {
    public static final z7f a = new Object();
    public static final yd4 b = new yd4("inferenceCommonLogEvent", f10.n(pvb.p(kvd.class, new ftd(1))));
    public static final yd4 c = new yd4("imageInfo", f10.n(pvb.p(kvd.class, new ftd(2))));
    public static final yd4 d = new yd4("subjectSegmenterOptions", f10.n(pvb.p(kvd.class, new ftd(3))));
    public static final yd4 e = new yd4("subjectInfos", f10.n(pvb.p(kvd.class, new ftd(4))));
    public static final yd4 f = new yd4("qualityScores", f10.n(pvb.p(kvd.class, new ftd(5))));

    @Override
    public final void a(Object obj, Object obj2) {
        lof lofVar = (lof) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, lofVar.a);
        ox7Var.a(c, lofVar.b);
        ox7Var.a(d, lofVar.c);
        ox7Var.a(e, lofVar.d);
        ox7Var.a(f, lofVar.e);
    }
}
