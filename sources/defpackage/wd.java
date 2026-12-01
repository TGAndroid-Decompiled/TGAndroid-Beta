package defpackage;

import j$.time.YearMonth;
public final class wd implements Runnable {
    public final pu7 a;
    public final int b;
    public final pu7 c;
    public final pu7 d;
    public final int e;
    public final int f;
    public final int h;

    public wd(pu7 pu7Var, int i, pu7 pu7Var2, pu7 pu7Var3, int i2, int i3, int i4) {
        this.a = pu7Var;
        this.b = i;
        this.c = pu7Var2;
        this.d = pu7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        pu7 pu7Var = this.a;
        int value = pu7Var.getValue();
        int i = this.b;
        pu7 pu7Var2 = this.c;
        pu7 pu7Var3 = this.d;
        if (value == i) {
            pu7Var2.setMinValue(1);
            try {
                pu7Var2.setMaxValue(YearMonth.of(2024, pu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                zd4.g(e, true);
                pu7Var2.setMaxValue(31);
            }
            pu7Var3.setMinValue(0);
            pu7Var3.setMaxValue(11);
        } else if (pu7Var.getValue() == this.e) {
            pu7Var3.setMinValue(0);
            int i2 = this.f;
            pu7Var3.setMaxValue(i2);
            if (pu7Var3.getValue() == i2) {
                pu7Var2.setMinValue(1);
                pu7Var2.setMaxValue(this.h);
                return;
            }
            pu7Var2.setMinValue(1);
            try {
                pu7Var2.setMaxValue(YearMonth.of(pu7Var.getValue(), pu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                zd4.g(e2, true);
                pu7Var2.setMaxValue(31);
            }
        } else {
            pu7Var2.setMinValue(1);
            try {
                pu7Var2.setMaxValue(YearMonth.of(pu7Var.getValue(), pu7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                zd4.g(e3, true);
                pu7Var2.setMaxValue(31);
            }
            pu7Var3.setMinValue(0);
            pu7Var3.setMaxValue(11);
        }
    }
}
