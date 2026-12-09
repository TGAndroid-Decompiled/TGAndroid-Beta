package defpackage;

import org.telegram.messenger.a;
public final class wob implements xx7, zx7 {
    public final yob a;

    @Override
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override
    public final void i(by7 by7Var, int i) {
        yob yobVar = this.a;
        yobVar.b();
        bna.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", bna.m1).apply();
        yobVar.invalidate();
        try {
            by7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
