package defpackage;
public final class ztd extends hbf {
    @Override
    public final ttd a(yyd yydVar) {
        ttd ttdVar;
        ttd ttdVar2 = ttd.d;
        synchronized (yydVar) {
            ttdVar = yydVar.b;
            if (ttdVar != ttdVar2) {
                yydVar.b = ttdVar2;
            }
        }
        return ttdVar;
    }

    @Override
    public final bud b(yyd yydVar) {
        bud budVar;
        bud budVar2 = bud.c;
        synchronized (yydVar) {
            budVar = yydVar.c;
            if (budVar != budVar2) {
                yydVar.c = budVar2;
            }
        }
        return budVar;
    }

    @Override
    public final void c(bud budVar, bud budVar2) {
        budVar.b = budVar2;
    }

    @Override
    public final void d(bud budVar, Thread thread) {
        budVar.a = thread;
    }

    @Override
    public final boolean e(yyd yydVar, ttd ttdVar, ttd ttdVar2) {
        synchronized (yydVar) {
            if (yydVar.b == ttdVar) {
                yydVar.b = ttdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(hud hudVar, Object obj, Object obj2) {
        synchronized (hudVar) {
            if (hudVar.a == obj) {
                hudVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(hud hudVar, bud budVar, bud budVar2) {
        synchronized (hudVar) {
            if (hudVar.c == budVar) {
                hudVar.c = budVar2;
                return true;
            }
            return false;
        }
    }
}
