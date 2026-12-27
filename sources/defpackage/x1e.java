package defpackage;
public final class x1e extends b6b {
    public boolean a0;

    @Override
    public final void onMeasure(int i, int i2) {
        J();
        if (getKeyboardHeight() == 0 && !this.a0) {
            int i3 = kq7.f1().getInt("kbd_height", an.M(200.0f));
            this.f = i3;
            setPadding(0, 0, 0, i3);
        } else {
            this.a0 = true;
            setPadding(0, 0, 0, 0);
        }
        super.onMeasure(i, i2);
    }
}
