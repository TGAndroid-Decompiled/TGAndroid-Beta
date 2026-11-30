package defpackage;

import org.telegram.messenger.a;
public final class zib implements yr7, as7 {
    public final bjb a;

    @Override
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override
    public final void i(cs7 cs7Var, int i) {
        bjb bjbVar = this.a;
        bjbVar.b();
        kha.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", kha.n1).apply();
        bjbVar.invalidate();
        try {
            cs7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
