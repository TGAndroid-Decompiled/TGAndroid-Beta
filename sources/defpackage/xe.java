package defpackage;

import j$.time.YearMonth;
public final class xe implements Runnable {
    public final ns7 a;
    public final int b;
    public final ns7 c;
    public final ns7 d;
    public final int e;
    public final int f;
    public final int h;

    public xe(ns7 ns7Var, int i, ns7 ns7Var2, ns7 ns7Var3, int i2, int i3, int i4) {
        this.a = ns7Var;
        this.b = i;
        this.c = ns7Var2;
        this.d = ns7Var3;
        this.e = i2;
        this.f = i3;
        this.h = i4;
    }

    @Override
    public final void run() {
        ns7 ns7Var = this.a;
        int value = ns7Var.getValue();
        int i = this.b;
        ns7 ns7Var2 = this.c;
        ns7 ns7Var3 = this.d;
        if (value == i) {
            ns7Var2.setMinValue(1);
            try {
                ns7Var2.setMaxValue(YearMonth.of(2024, ns7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e) {
                fd4.g(e, true);
                ns7Var2.setMaxValue(31);
            }
            ns7Var3.setMinValue(0);
            ns7Var3.setMaxValue(11);
        } else if (ns7Var.getValue() == this.e) {
            ns7Var3.setMinValue(0);
            int i2 = this.f;
            ns7Var3.setMaxValue(i2);
            if (ns7Var3.getValue() == i2) {
                ns7Var2.setMinValue(1);
                ns7Var2.setMaxValue(this.h);
                return;
            }
            ns7Var2.setMinValue(1);
            try {
                ns7Var2.setMaxValue(YearMonth.of(ns7Var.getValue(), ns7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e2) {
                fd4.g(e2, true);
                ns7Var2.setMaxValue(31);
            }
        } else {
            ns7Var2.setMinValue(1);
            try {
                ns7Var2.setMaxValue(YearMonth.of(ns7Var.getValue(), ns7Var3.getValue() + 1).lengthOfMonth());
            } catch (Exception e3) {
                fd4.g(e3, true);
                ns7Var2.setMaxValue(31);
            }
            ns7Var3.setMinValue(0);
            ns7Var3.setMaxValue(11);
        }
    }
}
