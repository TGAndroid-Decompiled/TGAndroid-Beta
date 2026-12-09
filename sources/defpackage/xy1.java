package defpackage;
public final class xy1 implements cv3 {
    public boolean a = false;
    public final float b;
    public final iua c;

    public xy1(float f, iua iuaVar) {
        this.b = f;
        this.c = iuaVar;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        if (!this.a && f >= this.b) {
            this.a = true;
            try {
                this.c.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
        }
    }
}
