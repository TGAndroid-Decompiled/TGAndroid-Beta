package defpackage;

import j$.time.YearMonth;
public final class wf implements Runnable {
    public final wy7 a;
    public final int b;
    public final wy7 c;
    public final wy7 d;
    public final int e;
    public final int f;
    public final int h;

    public wf(wy7 wy7Var, int i, wy7 wy7Var2, wy7 wy7Var3, int i2, int i3, int i4) {
        this.a = wy7Var;
        this.b = i;
        this.c = wy7Var2;
        this.d = wy7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        wy7 wy7Var = this.a;
        int value = wy7Var.getValue();
        int i = this.b;
        wy7 wy7Var2 = this.c;
        wy7 wy7Var3 = this.d;
        if (value == i) {
            wy7Var2.setMinValue(1);
            try {
                wy7Var2.setMaxValue(YearMonth.of(2024, wy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                tg4.g(e, true);
                wy7Var2.setMaxValue(31);
            }
            wy7Var3.setMinValue(0);
            wy7Var3.setMaxValue(11);
        } else if (wy7Var.getValue() == this.e) {
            wy7Var3.setMinValue(0);
            int i2 = this.f;
            wy7Var3.setMaxValue(i2);
            if (wy7Var3.getValue() == i2) {
                wy7Var2.setMinValue(1);
                wy7Var2.setMaxValue(this.h);
                return;
            }
            wy7Var2.setMinValue(1);
            try {
                wy7Var2.setMaxValue(YearMonth.of(wy7Var.getValue(), wy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                tg4.g(e2, true);
                wy7Var2.setMaxValue(31);
            }
        } else {
            wy7Var2.setMinValue(1);
            try {
                wy7Var2.setMaxValue(YearMonth.of(wy7Var.getValue(), wy7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                tg4.g(e3, true);
                wy7Var2.setMaxValue(31);
            }
            wy7Var3.setMinValue(0);
            wy7Var3.setMaxValue(11);
        }
    }
}
