package defpackage;
public final class xqa extends tm4 {
    public final vqa a;
    public final wqa b;
    public float c = 1.0f;

    public xqa(vqa vqaVar, wqa wqaVar) {
        this.a = vqaVar;
        this.b = wqaVar;
    }

    @Override
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
