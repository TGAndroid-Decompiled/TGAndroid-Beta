package defpackage;
public abstract class wk5 extends tab {
    @Override
    public final void invalidate() {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
