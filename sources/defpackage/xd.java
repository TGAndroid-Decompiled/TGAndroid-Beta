package defpackage;

import j$.time.YearMonth;
public final class xd implements Runnable {
    public final kt7 a;
    public final int b;
    public final kt7 c;
    public final kt7 d;
    public final int e;
    public final int f;
    public final int h;

    public xd(kt7 kt7Var, int i, kt7 kt7Var2, kt7 kt7Var3, int i2, int i3, int i4) {
        this.a = kt7Var;
        this.b = i;
        this.c = kt7Var2;
        this.d = kt7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        kt7 kt7Var = this.a;
        int value = kt7Var.getValue();
        int i = this.b;
        kt7 kt7Var2 = this.c;
        kt7 kt7Var3 = this.d;
        if (value == i) {
            kt7Var2.setMinValue(1);
            try {
                kt7Var2.setMaxValue(YearMonth.of(2024, kt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                ed4.g(e, true);
                kt7Var2.setMaxValue(31);
            }
            kt7Var3.setMinValue(0);
            kt7Var3.setMaxValue(11);
        } else if (kt7Var.getValue() == this.e) {
            kt7Var3.setMinValue(0);
            int i2 = this.f;
            kt7Var3.setMaxValue(i2);
            if (kt7Var3.getValue() == i2) {
                kt7Var2.setMinValue(1);
                kt7Var2.setMaxValue(this.h);
                return;
            }
            kt7Var2.setMinValue(1);
            try {
                kt7Var2.setMaxValue(YearMonth.of(kt7Var.getValue(), kt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                ed4.g(e2, true);
                kt7Var2.setMaxValue(31);
            }
        } else {
            kt7Var2.setMinValue(1);
            try {
                kt7Var2.setMaxValue(YearMonth.of(kt7Var.getValue(), kt7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                ed4.g(e3, true);
                kt7Var2.setMaxValue(31);
            }
            kt7Var3.setMinValue(0);
            kt7Var3.setMaxValue(11);
        }
    }
}
