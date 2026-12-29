package defpackage;

import j$.time.YearMonth;
public final class wf implements Runnable {
    public final c08 a;
    public final int b;
    public final c08 c;
    public final c08 d;
    public final int e;
    public final int f;
    public final int h;

    public wf(c08 c08Var, int i, c08 c08Var2, c08 c08Var3, int i2, int i3, int i4) {
        this.a = c08Var;
        this.b = i;
        this.c = c08Var2;
        this.d = c08Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        c08 c08Var = this.a;
        int value = c08Var.getValue();
        int i = this.b;
        c08 c08Var2 = this.c;
        c08 c08Var3 = this.d;
        if (value == i) {
            c08Var2.setMinValue(1);
            try {
                c08Var2.setMaxValue(YearMonth.of(2024, c08Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ug4.g(e, true);
                c08Var2.setMaxValue(31);
            }
            c08Var3.setMinValue(0);
            c08Var3.setMaxValue(11);
        } else if (c08Var.getValue() == this.e) {
            c08Var3.setMinValue(0);
            int i2 = this.f;
            c08Var3.setMaxValue(i2);
            if (c08Var3.getValue() == i2) {
                c08Var2.setMinValue(1);
                c08Var2.setMaxValue(this.h);
                return;
            }
            c08Var2.setMinValue(1);
            try {
                c08Var2.setMaxValue(YearMonth.of(c08Var.getValue(), c08Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ug4.g(e2, true);
                c08Var2.setMaxValue(31);
            }
        } else {
            c08Var2.setMinValue(1);
            try {
                c08Var2.setMaxValue(YearMonth.of(c08Var.getValue(), c08Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                ug4.g(e3, true);
                c08Var2.setMaxValue(31);
            }
            c08Var3.setMinValue(0);
            c08Var3.setMaxValue(11);
        }
    }
}
